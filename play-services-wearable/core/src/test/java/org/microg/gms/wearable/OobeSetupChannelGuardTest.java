package org.microg.gms.wearable;

import org.junit.After;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class OobeSetupChannelGuardTest {

    @After
    public void tearDown() {
        OobeSetupChannelGuard.get().resetForTests();
    }

    @Test
    public void setupChannelPathConstant() {
        assertEquals("/setup/channel", OobeSetupChannelGuard.SETUP_CHANNEL_PATH);
    }

    @Test
    public void defersBulkWhileSetupChannelOpen() {
        OobeSetupChannelGuard guard = OobeSetupChannelGuard.get();
        guard.noteOobePeer("peer-a");
        guard.markSetupChannelOpen("peer-a");
        assertTrue(guard.shouldDeferBulkTraffic("peer-a"));
        assertEquals(45_000L, guard.assetFetchInitialDelayMs("peer-a"));
        guard.markSetupChannelClosed("peer-a");
        assertTrue(guard.shouldDeferBulkTraffic("peer-a"));
    }

    @Test
    public void normalDelayWhenNotOobe() {
        OobeSetupChannelGuard guard = OobeSetupChannelGuard.get();
        assertFalse(guard.shouldDeferBulkTraffic("other"));
        assertEquals(1_500L, guard.assetFetchInitialDelayMs("other"));
    }
}