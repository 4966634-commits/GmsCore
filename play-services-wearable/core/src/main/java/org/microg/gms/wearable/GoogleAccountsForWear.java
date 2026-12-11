package org.microg.gms.wearable;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.os.Build;
import android.util.Log;

import org.microg.gms.auth.AuthConstants;
import org.microg.gms.wearable.diag.WearDiagnostics;

/**
 * Ensures phone-side Google account state is visible to GMS/Gmail before account matching.
 */
public final class GoogleAccountsForWear {
    private static final String TAG = "GoogleAccountsForWear";

    private static final String PKG_GMAIL = "com.google.android.gm";
    private static final String PKG_GMS = "com.google.android.gms";

    private GoogleAccountsForWear() {}

    public static Account[] getGoogleAccounts(Context context) {
        if (context == null) return new Account[0];
        AccountManager am = AccountManager.get(context);
        if (am == null) return new Account[0];
        Account[] accounts = am.getAccountsByType(AuthConstants.DEFAULT_ACCOUNT_TYPE);
        return accounts != null ? accounts : new Account[0];
    }

    public static int ensureVisibleForWearCompanion(Context context) {
        Account[] accounts = getGoogleAccounts(context);
        if (accounts.length == 0) {
            WearDiagnostics.info("account_match_no_google_accounts_on_phone");
            Log.w(TAG, "No com.google accounts on phone; Wear account matching will fail");
            return 0;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return accounts.length;
        }
        AccountManager am = AccountManager.get(context);
        if (am == null) return accounts.length;
        int patched = 0;
        for (Account account : accounts) {
            patched += ensureVisible(am, account, PKG_GMS);
            patched += ensureVisible(am, account, PKG_GMAIL);
        }
        if (patched > 0) {
            WearDiagnostics.info("account_match_visibility_patched count=" + patched);
        }
        return accounts.length;
    }

    private static int ensureVisible(AccountManager am, Account account, String packageName) {
        try {
            int vis = am.getAccountVisibility(account, packageName);
            if (vis == AccountManager.VISIBILITY_VISIBLE
                    || vis == AccountManager.VISIBILITY_USER_MANAGED_VISIBLE) {
                return 0;
            }
            am.setAccountVisibility(account, packageName, AccountManager.VISIBILITY_VISIBLE);
            Log.i(TAG, "Set account visibility for " + packageName + " account=" + account.name);
            return 1;
        } catch (Exception e) {
            Log.w(TAG, "Could not set visibility for " + packageName + ": " + e.getMessage());
            return 0;
        }
    }
}