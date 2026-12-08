/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;

import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.internal.IWearableCallbacks;

import org.microg.gms.wearable.diag.WearDiagnostics;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Tracks {@code /setup/oem_setup_info} ingest and completes stock
 * {@code ConnectionClient.awaitDataSyncCompletion} waiters (Binder txn 93).
 */
public final class OobeDataSyncGate {
    private static final String OEM_SETUP_PATH = "/setup/oem_setup_info";
    private static final long AWAIT_TIMEOUT_MS = 45_000L;

    private Handler mainHandler;
    private final Map<String, Set<String>> oemReadyPeers = new ConcurrentHashMap<>();
    private final Map<String, List<AwaitWaiter>> pendingAwaits = new ConcurrentHashMap<>();

    public static String oemSetupUriForPeer(String peerNodeId) {
        return "wear://" + peerNodeId + OEM_SETUP_PATH;
    }

    public boolean isOemSetupReady(String packageName, String peerNodeId) {
        if (packageName == null || peerNodeId == null) return false;
        Set<String> peers = oemReadyPeers.get(packageName);
        return peers != null && peers.contains(peerNodeId);
    }

    public boolean probeOemSetupInDatabase(WearableImpl wearable, String packageName, String peerNodeId) {
        if (wearable == null || packageName == null || peerNodeId == null) return false;
        Uri uri = Uri.parse(oemSetupUriForPeer(peerNodeId));
        DataHolder holder = wearable.getDataItemsByUriAsHolder(uri, packageName);
        try {
            return holder != null && holder.getCount() > 0;
        } finally {
            if (holder != null) holder.close();
        }
    }

    public void markOemSetupReady(String packageName, String peerNodeId) {
        if (packageName == null || peerNodeId == null) return;
        oemReadyPeers.computeIfAbsent(packageName, k -> ConcurrentHashMap.newKeySet()).add(peerNodeId);
        completePendingAwaits(peerNodeId, true);
    }

    public void registerAwait(String peerNodeId, IWearableCallbacks callbacks, Runnable onTimeout) {
        if (peerNodeId == null || callbacks == null) return;
        AwaitWaiter waiter = new AwaitWaiter(callbacks, onTimeout);
        pendingAwaits.computeIfAbsent(peerNodeId, k -> new ArrayList<>()).add(waiter);
        postOnMainDelayed(() -> {
            if (waiter.completed) return;
            waiter.completed = true;
            if (onTimeout != null) onTimeout.run();
        }, AWAIT_TIMEOUT_MS);
    }

    public void completePendingAwaits(String peerNodeId, boolean success) {
        List<AwaitWaiter> waiters = pendingAwaits.remove(peerNodeId);
        if (waiters == null || waiters.isEmpty()) return;
        Status status = success ? Status.SUCCESS : new Status(CommonStatusCodes.TIMEOUT);
        WearDiagnostics.info("oobe_await_data_sync_complete peer=" + peerNodeId
                + " success=" + success + " waiters=" + waiters.size());
        postOnMain(() -> {
            Iterator<AwaitWaiter> it = waiters.iterator();
            while (it.hasNext()) {
                AwaitWaiter w = it.next();
                if (w.completed) continue;
                w.completed = true;
                try {
                    w.callbacks.onStatus(status);
                } catch (RemoteException ignored) {
                }
            }
        });
    }

    private Handler getMainHandler() {
        if (mainHandler != null) return mainHandler;
        try {
            Looper looper = Looper.getMainLooper();
            if (looper != null) {
                mainHandler = new Handler(looper);
            }
        } catch (RuntimeException ignored) {
            // JVM unit tests without Robolectric
        }
        return mainHandler;
    }

    private void postOnMain(Runnable runnable) {
        Handler handler = getMainHandler();
        if (handler == null) {
            runnable.run();
            return;
        }
        if (Looper.myLooper() == handler.getLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    private void postOnMainDelayed(Runnable runnable, long delayMs) {
        Handler handler = getMainHandler();
        if (handler == null) {
            runnable.run();
        } else {
            handler.postDelayed(runnable, delayMs);
        }
    }

    private static final class AwaitWaiter {
        final IWearableCallbacks callbacks;
        final Runnable onTimeout;
        volatile boolean completed;

        AwaitWaiter(IWearableCallbacks callbacks, Runnable onTimeout) {
            this.callbacks = callbacks;
            this.onTimeout = onTimeout;
        }
    }
}