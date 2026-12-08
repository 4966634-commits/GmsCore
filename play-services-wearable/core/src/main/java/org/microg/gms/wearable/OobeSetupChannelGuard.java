package org.microg.gms.wearable;

import java.util.concurrent.ConcurrentHashMap;

/**
 * OOBE: {@code SetupChannel} uses Wear {@code ChannelClient} path {@code /setup/channel}.
 * Stock companion waits for watch status READY on that byte stream — not {@code awaitDataSyncCompletion}.
 */
public final class OobeSetupChannelGuard {

    public static final String SETUP_CHANNEL_PATH = "/setup/channel";

    private static final long OOBE_BULK_DEFER_MS = 120_000L;
    private static final long ASSET_FETCH_DELAY_OOBE_MS = 45_000L;
    private static final long ASSET_FETCH_DELAY_NORMAL_MS = 1_500L;

    private static final OobeSetupChannelGuard INSTANCE = new OobeSetupChannelGuard();

    private final ConcurrentHashMap<String, Long> activeSetupChannels = new ConcurrentHashMap<>();

    private volatile String oobePeerId;
    private volatile long oobeStartedAtMs;

    private OobeSetupChannelGuard() {
    }

    public static OobeSetupChannelGuard get() {
        return INSTANCE;
    }

    public void noteOobePeer(String peerNodeId) {
        if (peerNodeId == null || peerNodeId.isEmpty()) return;
        oobePeerId = peerNodeId;
        oobeStartedAtMs = System.currentTimeMillis();
    }

    public void markSetupChannelOpen(String peerNodeId) {
        if (peerNodeId == null || peerNodeId.isEmpty()) return;
        activeSetupChannels.put(peerNodeId, System.currentTimeMillis());
    }

    public void markSetupChannelClosed(String peerNodeId) {
        if (peerNodeId == null) return;
        activeSetupChannels.remove(peerNodeId);
    }

    public boolean isSetupChannelActive(String peerNodeId) {
        return peerNodeId != null && activeSetupChannels.containsKey(peerNodeId);
    }

    public boolean shouldDeferBulkTraffic(String peerNodeId) {
        if (isSetupChannelActive(peerNodeId)) return true;
        if (peerNodeId == null || oobePeerId == null || !peerNodeId.equals(oobePeerId)) return false;
        return System.currentTimeMillis() - oobeStartedAtMs < OOBE_BULK_DEFER_MS;
    }

    public long assetFetchInitialDelayMs(String peerNodeId) {
        return shouldDeferBulkTraffic(peerNodeId) ? ASSET_FETCH_DELAY_OOBE_MS : ASSET_FETCH_DELAY_NORMAL_MS;
    }

    public static boolean isSetupChannelPath(String path) {
        return SETUP_CHANNEL_PATH.equals(path);
    }

    /** Visible for tests */
    void resetForTests() {
        activeSetupChannels.clear();
        oobePeerId = null;
        oobeStartedAtMs = 0L;
    }
}