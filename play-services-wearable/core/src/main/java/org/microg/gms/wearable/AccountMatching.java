package org.microg.gms.wearable;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.util.Log;

import org.microg.gms.auth.AuthConstants;
import org.microg.gms.wearable.diag.WearDiagnostics;
import org.microg.gms.wearable.proto.AccountMatchingEntry;
import org.microg.gms.wearable.proto.AccountMatchingMessage;
import org.microg.gms.wearable.proto.ControlMessage;
import org.microg.gms.wearable.proto.RootMessage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Dispatches account-matching control messages: companion-driven handshake or passive replies.
 */
public class AccountMatching {
    private static final String TAG = "AccountMatching";

    private static final int CONTROL_ACCOUNT_MATCHING = NodeMigrationController.CTRL_ACCOUNT_MATCHING;

    private final WearableImpl wearable;

    public AccountMatching(WearableImpl wearable) {
        this.wearable = wearable;
    }

    public boolean handleControlMessage(WearableConnection connection, String sourceNodeId,
            ControlMessage control) {
        if (control == null) {
            return false;
        }

        if (control.type == null || control.type != CONTROL_ACCOUNT_MATCHING) {
            return false;
        }

        AccountMatchingMessage msg = control.accountMatching;
        if (msg == null) {
            Log.w(TAG, "ACCOUNT_MATCHING control message with null body");
            return true;
        }

        int type = AccountMatchingTypes.normalizeInbound(msg.type != null ? msg.type : 0);
        Log.d(TAG, "[" + sourceNodeId + "] account matching type=" + type);
        WearDiagnostics.info("account_matching peer=" + sourceNodeId + " type=" + type);

        AccountMatchCompanionService companion = wearable.getAccountMatchCompanionService();
        if (companion.isActiveForPeer(sourceNodeId)) {
            companion.onControlPayload(sourceNodeId, msg);
            return true;
        }

        switch (type) {
            case AccountMatchingTypes.GET_ACCOUNTS:
                sendAccountsResponse(connection, sourceNodeId);
                break;
            case AccountMatchingTypes.REMOVE_ACCOUNTS:
                sendRemoveAccountsConfirm(connection, sourceNodeId);
                break;
            default:
                break;
        }

        return true;
    }

    private void sendAccountsResponse(WearableConnection connection, String targetNodeId) {
        try {
            GoogleAccountsForWear.ensureVisibleForWearCompanion(wearable.getContext());
            List<AccountMatchingEntry> entries = new ArrayList<>();
            AccountManager am = AccountManager.get(wearable.getContext());
            if (am != null) {
                for (Account account : am.getAccountsByType(AuthConstants.DEFAULT_ACCOUNT_TYPE)) {
                    if (account == null) continue;
                    entries.add(new AccountMatchingEntry.Builder()
                            .nameMaybe(account.name)
                            .id(account.name)
                            .build());
                }
            }
            AccountMatchingMessage reply = new AccountMatchingMessage.Builder()
                    .type(AccountMatchingTypes.ACCOUNTS_RESPONSE)
                    .entries(entries)
                    .build();

            connection.writeMessage(buildControlMessage(reply));
            WearDiagnostics.info("account_matching_response peer=" + targetNodeId
                    + " entries=" + entries.size());
            Log.d(TAG, "Sent ACCOUNTS_RESPONSE count=" + entries.size() + " for " + targetNodeId);

        } catch (IOException e) {
            Log.e(TAG, "Failed to send ACCOUNTS_RESPONSE for " + targetNodeId, e);
        }
    }

    private void sendRemoveAccountsConfirm(WearableConnection connection, String targetNodeId) {
        try {
            AccountMatchingMessage reply = new AccountMatchingMessage.Builder()
                    .type(AccountMatchingTypes.REMOVE_ACCOUNTS_CONFIRM)
                    .build();

            connection.writeMessage(buildControlMessage(reply));
            Log.d(TAG, "Sent REMOVE_ACCOUNTS_CONFIRM for " + targetNodeId);

        } catch (IOException e) {
            Log.e(TAG, "Failed to send REMOVE_ACCOUNTS_CONFIRM for " + targetNodeId, e);
        }
    }

    private RootMessage buildControlMessage(AccountMatchingMessage msg) {
        ControlMessage ctrl = new ControlMessage.Builder()
                .type(CONTROL_ACCOUNT_MATCHING)
                .accountMatching(msg)
                .build();

        return new RootMessage.Builder()
                .controlMessage(ctrl)
                .build();
    }
}