package org.microg.gms.wearable;

import android.accounts.Account;

import org.microg.gms.wearable.proto.AccountMatchingEntry;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Compares watch enrolled Google accounts to this phone's {@code com.google} accounts.
 */
public final class AccountsMatcher {
    private AccountsMatcher() {}

    public static Set<String> phoneAccountKeys(Account[] phoneGoogleAccounts) {
        Set<String> keys = new HashSet<>();
        if (phoneGoogleAccounts == null) {
            return keys;
        }
        for (Account account : phoneGoogleAccounts) {
            if (account == null) continue;
            addKey(keys, account.name);
        }
        return keys;
    }

    public static Set<String> watchAccountKeys(List<AccountMatchingEntry> watchEntries) {
        Set<String> keys = new HashSet<>();
        if (watchEntries == null) {
            return keys;
        }
        for (AccountMatchingEntry entry : watchEntries) {
            if (entry == null) continue;
            addKey(keys, entry.nameMaybe);
            addKey(keys, entry.id);
        }
        return keys;
    }

    /** True when watch and phone share at least one Google account identity. */
    public static boolean hasIntersection(List<AccountMatchingEntry> watchEntries,
            Account[] phoneGoogleAccounts) {
        Set<String> phone = phoneAccountKeys(phoneGoogleAccounts);
        if (phone.isEmpty()) {
            return false;
        }
        Set<String> watch = watchAccountKeys(watchEntries);
        for (String w : watch) {
            if (phone.contains(w)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Watch accounts that must be removed so only phone Google accounts remain enrolled on watch.
     */
    public static List<AccountMatchingEntry> accountsToRemove(List<AccountMatchingEntry> watchEntries,
            Account[] phoneGoogleAccounts) {
        return accountsToRemoveForPhoneKeys(watchEntries, phoneAccountKeys(phoneGoogleAccounts));
    }

    public static boolean isSatisfied(List<AccountMatchingEntry> watchEntries,
            Account[] phoneGoogleAccounts) {
        if (phoneGoogleAccounts == null || phoneGoogleAccounts.length == 0) {
            return false;
        }
        return isSatisfiedForPhoneKeys(watchEntries, phoneAccountKeys(phoneGoogleAccounts));
    }

    static boolean isSatisfiedForPhoneKeys(List<AccountMatchingEntry> watchEntries,
            Set<String> phoneKeys) {
        if (phoneKeys == null || phoneKeys.isEmpty()) {
            return false;
        }
        if (watchEntries == null || watchEntries.isEmpty()) {
            return false;
        }
        Set<String> watch = watchAccountKeys(watchEntries);
        if (watch.isEmpty()) {
            return false;
        }
        for (String w : watch) {
            if (!phoneKeys.contains(w)) {
                return false;
            }
        }
        for (String w : watch) {
            if (phoneKeys.contains(w)) {
                return true;
            }
        }
        return false;
    }

    static List<AccountMatchingEntry> accountsToRemoveForPhoneKeys(
            List<AccountMatchingEntry> watchEntries, Set<String> phoneKeys) {
        List<AccountMatchingEntry> remove = new ArrayList<>();
        if (watchEntries == null || watchEntries.isEmpty()) {
            return remove;
        }
        for (AccountMatchingEntry entry : watchEntries) {
            if (entry == null) continue;
            String canonical = canonicalKey(entry.nameMaybe, entry.id);
            if (canonical == null) continue;
            if (!phoneKeys.contains(canonical)) {
                remove.add(entry);
            }
        }
        return remove;
    }

    private static String canonicalKey(String nameMaybe, String id) {
        if (!isEmpty(nameMaybe)) {
            return normalizeEmail(nameMaybe);
        }
        if (!isEmpty(id)) {
            return normalizeEmail(id);
        }
        return null;
    }

    private static void addKey(Set<String> keys, String raw) {
        if (isEmpty(raw)) return;
        keys.add(normalizeEmail(raw));
    }

    private static boolean isEmpty(String s) {
        return s == null || s.isEmpty();
    }

    static String normalizeEmail(String raw) {
        return raw.trim().toLowerCase(Locale.US);
    }
}