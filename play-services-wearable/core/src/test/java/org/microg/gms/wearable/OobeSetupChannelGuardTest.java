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
    public void defersBulkWhileAwaitingWatchReady() {
        OobeSetupChannelGuard guard = OobeSetupChannelGuard.get();
        guard.noteOobePeer("peer-a");
        guard.markSetupChannelOpen("peer-a");
        assertTrue(guard.shouldDeferBulkTraffic("peer-a"));
        assertTrue(guard.shouldBlockAssetFetch("peer-a"));
        assertFalse(guard.shouldDeferOutboundDataItem("peer-a", "/setup/phone_layer_ready/x"));
        assertTrue(guard.shouldDeferOutboundDataItem("peer-a", "/bridger/stream_item"));
        guard.markSetupWatchReady("peer-a");
        assertFalse(guard.shouldDeferBulkTraffic("peer-a"));
    }

    @Test
    public void noDeferForUnrelatedPeer() {
        OobeSetupChannelGuard guard = OobeSetupChannelGuard.get();
        assertFalse(guard.shouldDeferBulkTraffic("other"));
    }

    @Test
    public void bulkHoldUntilWatchReadyExplicitArm() {
        OobeSetupChannelGuard guard = OobeSetupChannelGuard.get();
        guard.armBulkSyncHold("peer-w", "test");
        assertTrue(guard.shouldHoldBulkSync("peer-w"));
        guard.markSetupWatchReady("peer-w");
        assertFalse(guard.shouldHoldBulkSync("peer-w"));
    }

    @Test
    public void detectsReadyStatusPayload() {
        byte[] ready = new byte[] {0x08, 0x01};
        assertTrue(OobeSetupChannelGuard.payloadLooksLikeWatchReady(ready));
        OobeSetupChannelGuard guard = OobeSetupChannelGuard.get();
        guard.markSetupChannelOpen("peer-b");
        assertTrue(guard.noteSetupChannelInbound("peer-b", ready, true));
        assertTrue(guard.isWatchReady("peer-b"));
    }

    @Test
    public void detectsResumableReadyStatusPayload() {
        byte[] resumable = new byte[] {0x08, 0x0a};
        assertTrue(OobeSetupChannelGuard.payloadLooksLikeWatchReadyResumable(resumable));
        byte[] startResumable = new byte[] {0x08, 0x0b};
        assertTrue(OobeSetupChannelGuard.payloadLooksLikeStartResumableOobe(startResumable));
        OobeSetupChannelGuard guard = OobeSetupChannelGuard.get();
        guard.markSetupChannelOpen("peer-r");
        assertTrue(guard.noteSetupChannelInbound("peer-r", resumable, true));
        assertTrue(guard.isWatchReady("peer-r"));
    }
}