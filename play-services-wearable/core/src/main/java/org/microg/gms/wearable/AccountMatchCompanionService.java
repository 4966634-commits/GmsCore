package org.microg.gms.wearable;

import android.accounts.Account;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import org.microg.gms.wearable.bluetooth.WearRfcommOutboundDefer;
import org.microg.gms.wearable.diag.WearDiagnostics;
import org.microg.gms.wearable.proto.AccountMatchingEntry;
import org.microg.gms.wearable.proto.AccountMatchingMessage;
import org.microg.gms.wearable.proto.ControlMessage;
import org.microg.gms.wearable.proto.RootMessage;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Phone-driven AsyncAcctMatchCtr state machine for re-pin / phone-switch migration.
 */
public class AccountMatchCompanionService {
    private static final String TAG = "AccountMatchCompanion";

    private static final int CONTROL_ACCOUNT_MATCHING = NodeMigrationController.CTRL_ACCOUNT_MATCHING;

    private static final int MAX_DELIVERY_RETRIES = 3;
    private static final long RETRY_MS = 1000L;
    private static final long SESSION_TIMEOUT_MS = 45_000L;

    private final WearableImpl wearable;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    private final AtomicReference<Session> activeSession = new AtomicReference<>(null);

    public AccountMatchCompanionService(WearableImpl wearable) {
        this.wearable = wearable;
    }

    public boolean isActiveForPeer(String peerNodeId) {
        Session s = activeSession.get();
        return s != null && peerNodeId != null && peerNodeId.equals(s.peerNodeId);
    }

    public boolean isActiveForAddress(String btAddress) {
        Session s = activeSession.get();
        return s != null && btAddress != null
                && btAddress.equalsIgnoreCase(s.btAddress);
    }

    /**
     * Runs companion account match on this thread until success, failure, or timeout.
     */
    public boolean runHandshakeBlocking(String peerNodeId, String btAddress, WearableWriter writer) {
        if (peerNodeId == null || writer == null) {
            return false;
        }
        GoogleAccountsForWear.ensureVisibleForWearCompanion(wearable.getContext());
        Account[] phoneAccounts = GoogleAccountsForWear.getGoogleAccounts(wearable.getContext());
        if (phoneAccounts.length == 0) {
            WearDiagnostics.info("account_match_abort peer=" + peerNodeId + " reason=no_phone_google");
            return false;
        }

        WearRfcommOutboundDefer.clearDeferForControlPlane(btAddress);
        WearRfcommOutboundDefer.noteAccountMatchControlPlane(btAddress);
        if (btAddress != null) {
            wearable.ensureOutboundSecureRfcomm(btAddress, null, "account_match_control_plane");
        }

        Session session = new Session(peerNodeId, btAddress, writer);
        if (!activeSession.compareAndSet(null, session)) {
            Log.w(TAG, "Account match already running");
            return false;
        }

        WearDiagnostics.info("account_match_begin peer=" + peerNodeId + " address=" + btAddress);
        try {
            sendGetAccounts(session);
            boolean ok = session.done.await(SESSION_TIMEOUT_MS, TimeUnit.MILLISECONDS);
            if (!ok) {
                WearDiagnostics.info("account_match_timeout peer=" + peerNodeId);
                session.finish(false, "timeout");
            }
            return session.success.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            session.finish(false, "interrupted");
            return false;
        } finally {
            activeSession.compareAndSet(session, null);
            WearRfcommOutboundDefer.clearAccountMatchControlPlane(btAddress);
        }
    }

    public void onControlPayload(String peerNodeId, AccountMatchingMessage msg) {
        Session session = activeSession.get();
        if (session == null || msg == null || !peerNodeId.equals(session.peerNodeId)) {
            return;
        }
        int type = AccountMatchingTypes.normalizeInbound(msg.type != null ? msg.type : 0);
        WearDiagnostics.info("account_match_in peer=" + peerNodeId + " type=" + type);

        if (AccountMatchingTypes.isTerminal(type)) {
            String detail = msg.exceptionMessage != null ? msg.exceptionMessage : "peer_terminal";
            session.finish(false, detail);
            return;
        }

        switch (type) {
            case AccountMatchingTypes.ACCOUNTS_RESPONSE:
                handleAccountsResponse(session, msg);
                break;
            case AccountMatchingTypes.REMOVE_ACCOUNTS_CONFIRM:
                handleRemoveConfirm(session, msg);
                break;
            default:
                break;
        }
    }

    private void handleAccountsResponse(Session session, AccountMatchingMessage msg) {
        session.cancelRetry();
        List<AccountMatchingEntry> watchEntries = msg.entries;
        Account[] phone = GoogleAccountsForWear.getGoogleAccounts(wearable.getContext());

        if (!AccountsMatcher.hasIntersection(watchEntries, phone)) {
            WearDiagnostics.info("account_match_no_intersection peer=" + session.peerNodeId);
            if (session.deliveryAttempt.incrementAndGet() >= MAX_DELIVERY_RETRIES) {
                session.finish(false, "no_intersection");
                return;
            }
            scheduleRetry(session, "no_intersection_retry");
            return;
        }

        List<AccountMatchingEntry> toRemove = AccountsMatcher.accountsToRemove(watchEntries, phone);
        if (toRemove.isEmpty()) {
            if (AccountsMatcher.isSatisfied(watchEntries, phone)) {
                session.finish(true, "already_satisfied");
            } else {
                scheduleRetry(session, "resync");
            }
            return;
        }

        sendRemoveAccounts(session, toRemove);
    }

    private void handleRemoveConfirm(Session session, AccountMatchingMessage msg) {
        session.cancelRetry();
        List<AccountMatchingEntry> remaining = msg.entries;
        Account[] phone = GoogleAccountsForWear.getGoogleAccounts(wearable.getContext());
        if (AccountsMatcher.isSatisfied(remaining, phone)) {
            session.finish(true, "remove_confirmed");
            return;
        }
        if (session.deliveryAttempt.incrementAndGet() >= MAX_DELIVERY_RETRIES) {
            session.finish(false, "verify_failed");
            return;
        }
        scheduleRetry(session, "verify_retry");
    }

    private void scheduleRetry(Session session, String reason) {
        session.cancelRetry();
        Runnable retry = () -> {
            if (session.finished.get()) return;
            WearDiagnostics.info("account_match_retry peer=" + session.peerNodeId + " reason=" + reason);
            sendGetAccounts(session);
        };
        session.retryRunnable = retry;
        mainHandler.postDelayed(retry, RETRY_MS);
    }

    private void sendGetAccounts(Session session) {
        AccountMatchingMessage body = new AccountMatchingMessage.Builder()
                .type(AccountMatchingTypes.GET_ACCOUNTS)
                .build();
        enqueueControl(session, body);
        Log.d(TAG, "Sent GET_ACCOUNTS to " + session.peerNodeId);
    }

    private void sendRemoveAccounts(Session session, List<AccountMatchingEntry> entries) {
        AccountMatchingMessage body = new AccountMatchingMessage.Builder()
                .type(AccountMatchingTypes.REMOVE_ACCOUNTS)
                .entries(entries)
                .build();
        enqueueControl(session, body);
        Log.d(TAG, "Sent REMOVE_ACCOUNTS count=" + entries.size() + " to " + session.peerNodeId);
    }

    private void enqueueControl(Session session, AccountMatchingMessage body) {
        RootMessage root = new RootMessage.Builder()
                .controlMessage(new ControlMessage.Builder()
                        .type(CONTROL_ACCOUNT_MATCHING)
                        .accountMatching(body)
                        .build())
                .build();
        session.writer.enqueueFirst(root);
    }

    private final class Session {
        final String peerNodeId;
        final String btAddress;
        final WearableWriter writer;
        final CountDownLatch done = new CountDownLatch(1);
        final AtomicBoolean finished = new AtomicBoolean(false);
        final AtomicBoolean success = new AtomicBoolean(false);
        final AtomicInteger deliveryAttempt = new AtomicInteger(0);
        volatile Runnable retryRunnable;

        Session(String peerNodeId, String btAddress, WearableWriter writer) {
            this.peerNodeId = peerNodeId;
            this.btAddress = btAddress;
            this.writer = writer;
        }

        void cancelRetry() {
            Runnable r = retryRunnable;
            if (r != null) {
                mainHandler.removeCallbacks(r);
            }
        }

        void finish(boolean ok, String reason) {
            if (!finished.compareAndSet(false, true)) {
                return;
            }
            cancelRetry();
            success.set(ok);
            WearDiagnostics.info("account_match_complete peer=" + peerNodeId
                    + " success=" + ok + " reason=" + reason);
            Log.i(TAG, "Account match " + (ok ? "succeeded" : "failed")
                    + " for " + peerNodeId + ": " + reason);
            done.countDown();
        }
    }
}