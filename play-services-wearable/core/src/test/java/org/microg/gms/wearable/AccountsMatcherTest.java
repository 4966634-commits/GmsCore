package org.microg.gms.wearable;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.microg.gms.wearable.proto.AccountMatchingEntry;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AccountsMatcherTest {

    @Test
    public void findsIntersectionCaseInsensitive() {
        List<AccountMatchingEntry> watch = Collections.singletonList(
                new AccountMatchingEntry.Builder()
                        .nameMaybe("User@Gmail.COM")
                        .id("user@gmail.com")
                        .build());
        Set<String> phone = new HashSet<>(Collections.singletonList("user@gmail.com"));
        assertTrue(AccountsMatcher.isSatisfiedForPhoneKeys(watch, phone));
    }

    @Test
    public void listsStaleWatchAccountsToRemove() {
        List<AccountMatchingEntry> watch = Arrays.asList(
                new AccountMatchingEntry.Builder().nameMaybe("old@gmail.com").build(),
                new AccountMatchingEntry.Builder().nameMaybe("keep@gmail.com").build());
        Set<String> phone = new HashSet<>(Collections.singletonList("keep@gmail.com"));
        List<AccountMatchingEntry> remove =
                AccountsMatcher.accountsToRemoveForPhoneKeys(watch, phone);
        assertEquals(1, remove.size());
        assertEquals("old@gmail.com", remove.get(0).nameMaybe);
    }

    @Test
    public void satisfiedWhenWatchSubsetOfPhone() {
        List<AccountMatchingEntry> watch = Collections.singletonList(
                new AccountMatchingEntry.Builder().nameMaybe("keep@gmail.com").build());
        Set<String> phone = new HashSet<>(Collections.singletonList("keep@gmail.com"));
        assertTrue(AccountsMatcher.isSatisfiedForPhoneKeys(watch, phone));
    }

    @Test
    public void notSatisfiedWhenPhoneEmpty() {
        List<AccountMatchingEntry> watch = Collections.singletonList(
                new AccountMatchingEntry.Builder().nameMaybe("x@gmail.com").build());
        assertFalse(AccountsMatcher.isSatisfiedForPhoneKeys(watch, Collections.emptySet()));
    }
}