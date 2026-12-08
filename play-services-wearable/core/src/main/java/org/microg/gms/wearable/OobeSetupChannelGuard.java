package org.microg.gms.wearable;

import org.microg.gms.wearable.diag.WearDiagnostics;

import java.util.concurrent.ConcurrentHashMap;

/**
 * OOBE: {@code SetupChannel} uses Wear {@code ChannelClient} path {@code /setup/channel}.
 * Stock companion waits for watch status READY on that byte stream — not {@code awaitDataSyncCompletion}.
 */
public final class OobeSetupChannelGuard {

    public static final String SETUP_CHANNEL_PATH = "/setup/channel";

    /** After OOBE peer marked, bulk stays deferred until watch-ready or channel safety. */
    private static final long OOBE_BULK_DEFER_MS = 120_000L;
    /** Hard stop waiting for READY status on setup channel (release flood). */
    private static final long SETUP_READY_SAFETY_MS = 180_000L;

    private static final OobeSetupChannelGuard INSTANCE = new OobeSetupChannelGuard();

    private final ConcurrentHashMap<String, Long> activeSetupChannels = new ConcurrentHashMap<>();
    /** Peer is waiting for inbound READY on /setup/channel. */
    private final ConcurrentHashMap<String, Long> awaitingWatchReadySince = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Boolean> watchReadyConfirmed = new ConcurrentHashMap<>();

    private volatile String oobePeerId;
    private volatile long oobeStartedAtMs;
    public interface WatchReadyRelease {
        void onWatchReady(String peerNodeId);
    }

    private volatile WatchReadyRelease watchReadyRelease;

    private OobeSetupChannelGuard() {
    }

    public static OobeSetupChannelGuard get() {
        return INSTANCE;
    }

    public void setWatchReadyRelease(WatchReadyRelease release) {
        this.watchReadyRelease = release;
    }

    public void noteOobePeer(String peerNodeId) {
        if (peerNodeId == null || peerNodeId.isEmpty()) return;
        oobePeerId = peerNodeId;
        oobeStartedAtMs = System.currentTimeMillis();
        watchReadyConfirmed.remove(peerNodeId);
        awaitingWatchReadySince.remove(peerNodeId);
    }

    public void markSetupChannelOpen(String peerNodeId) {
        if (peerNodeId == null || peerNodeId.isEmpty()) return;
        long now = System.currentTimeMillis();
        activeSetupChannels.put(peerNodeId, now);
        awaitingWatchReadySince.put(peerNodeId, now);
        watchReadyConfirmed.remove(peerNodeId);
    }

    public void markSetupChannelClosed(String peerNodeId) {
        if (peerNodeId == null) return;
        activeSetupChannels.remove(peerNodeId);
    }

    public void markSetupWatchReady(String peerNodeId) {
        if (peerNodeId == null || peerNodeId.isEmpty()) return;
        if (watchReadyConfirmed.putIfAbsent(peerNodeId, Boolean.TRUE) != null) {
            return;
        }
        awaitingWatchReadySince.remove(peerNodeId);
        activeSetupChannels.remove(peerNodeId);
        WearDiagnostics.info("oobe_setup_watch_ready peer=" + peerNodeId);
        WatchReadyRelease release = watchReadyRelease;
        if (release != null) {
            release.onWatchReady(peerNodeId);
        }
    }

    public boolean isWatchReady(String peerNodeId) {
        return peerNodeId != null && Boolean.TRUE.equals(watchReadyConfirmed.get(peerNodeId));
    }

    public boolean isSetupChannelActive(String peerNodeId) {
        return peerNodeId != null && activeSetupChannels.containsKey(peerNodeId);
    }

    public boolean isAwaitingWatchReady(String peerNodeId) {
        if (peerNodeId == null) return false;
        if (isWatchReady(peerNodeId)) return false;
        Long since = awaitingWatchReadySince.get(peerNodeId);
        if (since == null) {
            return isSetupChannelActive(peerNodeId);
        }
        long elapsed = System.currentTimeMillis() - since;
        if (elapsed > SETUP_READY_SAFETY_MS) {
            awaitingWatchReadySince.remove(peerNodeId);
            WearDiagnostics.info("oobe_setup_ready_safety_release peer=" + peerNodeId
                    + " waitedMs=" + elapsed);
            return false;
        }
        return true;
    }

  /**
   * Blocks asset fetch, batched {@link DataTransport} sync, and bulk {@link SetDataItem} TX.
   */
    public boolean shouldDeferBulkTraffic(String peerNodeId) {
        if (isAwaitingWatchReady(peerNodeId)) return true;
        if (isSetupChannelActive(peerNodeId)) return true;
        if (peerNodeId == null || oobePeerId == null || !peerNodeId.equals(oobePeerId)) return false;
        if (isWatchReady(peerNodeId)) return false;
        return System.currentTimeMillis() - oobeStartedAtMs < OOBE_BULK_DEFER_MS;
    }

    public boolean shouldBlockAssetFetch(String peerNodeId) {
        return shouldDeferBulkTraffic(peerNodeId);
    }

    public boolean shouldDeferOutboundDataItem(String peerNodeId, String dataPath) {
        if (!shouldDeferBulkTraffic(peerNodeId)) return false;
        return !isSetupExemptDataPath(dataPath);
    }

    public static boolean isSetupExemptDataPath(String dataPath) {
        if (dataPath == null || dataPath.isEmpty()) return false;
        return dataPath.contains("/setup/");
    }

    /**
     * Inbound payload on /setup/channel — heuristically detect protobuf status READY (1).
     */
    public boolean noteSetupChannelInbound(String peerNodeId, byte[] payload, boolean finalMessage) {
        if (peerNodeId == null || payload == null || payload.length == 0) return false;
        if (!isSetupChannelActive(peerNodeId) && !isAwaitingWatchReady(peerNodeId)) {
            return false;
        }
        if (payloadLooksLikeWatchReady(payload)) {
            markSetupWatchReady(peerNodeId);
            return true;
        }
        if (finalMessage && payload.length >= 1) {
            WearDiagnostics.info("oobe_setup_channel_inbound peer=" + peerNodeId
                    + " bytes=" + payload.length + " final=true");
        }
        return false;
    }

    static boolean payloadLooksLikeWatchReady(byte[] payload) {
        if (payload == null) return false;
        for (int i = 0; i < payload.length - 1; i++) {
            // protobuf field 1, varint 1 (READY)
            if (payload[i] == 0x08 && (payload[i + 1] & 0xFF) == 0x01) {
                return true;
            }
        }
        return false;
    }

    public static boolean isSetupChannelPath(String path) {
        return SETUP_CHANNEL_PATH.equals(path);
    }

    /** Visible for tests */
    void resetForTests() {
        activeSetupChannels.clear();
        awaitingWatchReadySince.clear();
        watchReadyConfirmed.clear();
        oobePeerId = null;
        oobeStartedAtMs = 0L;
        watchReadyRelease = null;
    }
}