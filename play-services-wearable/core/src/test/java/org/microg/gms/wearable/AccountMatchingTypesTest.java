package org.microg.gms.wearable;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class AccountMatchingTypesTest {

    @Test
    public void normalizesLegacyWireValues() {
        assertEquals(AccountMatchingTypes.GET_ACCOUNTS,
                AccountMatchingTypes.normalizeInbound(1));
        assertEquals(AccountMatchingTypes.ACCOUNTS_RESPONSE,
                AccountMatchingTypes.normalizeInbound(2));
        assertEquals(AccountMatchingTypes.ERROR,
                AccountMatchingTypes.normalizeInbound(6));
    }
}