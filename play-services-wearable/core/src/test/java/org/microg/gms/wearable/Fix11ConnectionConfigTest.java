package org.microg.gms.wearable;

import com.google.android.gms.wearable.ConnectionConfiguration;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class Fix11ConnectionConfigTest {

    private static ConnectionConfiguration cfg(String name, String address, int role) {
        return new ConnectionConfiguration(
                name, address, WearableImpl.TYPE_BLUETOOTH_RFCOMM, role, true,
                false, null, true, null, "com.heytap.health.international", 0, null,
                false, true, null, true, null, 0, 0);
    }

    @Test
    public void sameAddressDifferentRolesDoNotMerge() {
        ConnectionConfiguration server = cfg("server", "AA:BB:CC:DD:EE:FF", WearableImpl.ROLE_SERVER);
        ConnectionConfiguration client = cfg("AA:BB:CC:DD:EE:FF", "AA:BB:CC:DD:EE:FF",
                WearableImpl.ROLE_CLIENT);
        assertFalse(WearableImpl.connectionSameAddressAndRole(server, client));
    }

    @Test
    public void sameAddressSameRoleMatches() {
        ConnectionConfiguration a = cfg("server", "AA:BB:CC:DD:EE:FF", WearableImpl.ROLE_SERVER);
        ConnectionConfiguration b = cfg("server", "aa:bb:cc:dd:ee:ff", WearableImpl.ROLE_SERVER);
        assertTrue(WearableImpl.connectionSameAddressAndRole(a, b));
    }
}