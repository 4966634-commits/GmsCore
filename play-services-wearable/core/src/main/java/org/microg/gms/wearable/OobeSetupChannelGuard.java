package org.microg.gms.wearable;

import org.microg.gms.wearable.diag.WearDiagnostics;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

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
    /** Until watch SetupChannel READY — stock GMS defers datatransport (OP7 ~83s after READY). */
    private final ConcurrentHashMap<String, Long> bulkSyncHeldSince = new ConcurrentHashMap<>();
    /** Peer is waiting for inbound READY on /setup/channel. */
    private final ConcurrentHashMap<String, Long> awaitingWatchReadySince = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Boolean> watchReadyConfirmed = new ConcurrentHashMap<>();
    private final AtomicInteger bulkBlockLogCounter = new AtomicInteger();
    private final ConcurrentHashMap<String, AtomicInteger> setupChannelDataInCount =
            new ConcurrentHashMap<>();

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
        armBulkSyncHold(peerNodeId, "note_oobe_peer");
    }

    /** Hold SyncStart / datatransport / assets until {@link #markSetupWatchReady}. */
    public void armBulkSyncHold(String peerNodeId, String reason) {
        if (peerNodeId == null || peerNodeId.isEmpty()) return;
        if (isWatchReady(peerNodeId)) return;
        bulkSyncHeldSince.put(peerNodeId, System.currentTimeMillis());
        WearDiagnostics.info("oobe_lifecycle_gate_arm peer=" + peerNodeId + " reason=" + reason);
    }

    public void markSetupChannelOpen(String peerNodeId) {
        if (peerNodeId == null || peerNodeId.isEmpty()) return;
        long now = System.currentTimeMillis();
        activeSetupChannels.put(peerNodeId, now);
        awaitingWatchReadySince.put(peerNodeId, now);
        watchReadyConfirmed.remove(peerNodeId);
        armBulkSyncHold(peerNodeId, "setup_channel_open");
        WearDiagnostics.info("oobe_setup_channel_awaiting_ready peer=" + peerNodeId);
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
        bulkSyncHeldSince.remove(peerNodeId);
        WearDiagnostics.info("oobe_setup_watch_ready peer=" + peerNodeId);
        WearDiagnostics.info("oobe_lifecycle_gate_release peer=" + peerNodeId + " trigger=watch_ready");
        if (watchReadyRelease != null) {
            watchReadyRelease.onWatchReady(peerNodeId);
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
            WearDiagnostics.info("oobe_setup_ready_safety_timeout peer=" + peerNodeId
                    + " waitedMs=" + elapsed + " bulk_still_held="
                    + bulkSyncHeldSince.containsKey(peerNodeId));
            return false;
        }
        return true;
    }

    /**
     * Stock GMS ordering: no datatransport/asset flood on RFCOMM until SetupChannel READY.
     */
    public boolean shouldHoldBulkSync(String peerNodeId) {
        if (peerNodeId == null || peerNodeId.isEmpty()) return false;
        if (isWatchReady(peerNodeId)) return false;
        if (bulkSyncHeldSince.containsKey(peerNodeId)) return true;
        if (isSetupChannelActive(peerNodeId)) return true;
        if (isAwaitingWatchReady(peerNodeId)) return true;
        if (oobePeerId != null && peerNodeId.equals(oobePeerId)
                && System.currentTimeMillis() - oobeStartedAtMs < OOBE_BULK_DEFER_MS) {
            return true;
        }
        return false;
    }

    public void logBulkBlocked(String peerNodeId, String kind) {
        if (!shouldHoldBulkSync(peerNodeId)) return;
        int n = bulkBlockLogCounter.incrementAndGet();
        if (n <= 8 || n % 40 == 0) {
            WearDiagnostics.info("oobe_lifecycle_gate_block peer=" + peerNodeId
                    + " kind=" + kind + " total=" + n);
        }
    }

  /**
   * Blocks asset fetch, batched {@link DataTransport} sync, and bulk {@link SetDataItem} TX.
   */
    public boolean shouldDeferBulkTraffic(String peerNodeId) {
        return shouldHoldBulkSync(peerNodeId);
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
        if (dataPath.contains("/setup/")) return true;
        return PhoneSwitchingSupport.isPhoneSwitchingDataPath(dataPath);
    }

    /**
     * Inbound payload on /setup/channel — heuristically detect protobuf status READY (1).
     */
    public boolean noteSetupChannelInbound(String peerNodeId, byte[] payload, boolean finalMessage) {
        if (peerNodeId == null || payload == null || payload.length == 0) return false;
        if (!isSetupChannelActive(peerNodeId) && !isAwaitingWatchReady(peerNodeId)) {
            return false;
        }
        recordSetupChannelDataIn(peerNodeId, payload.length);
        if (payloadLooksLikeWatchReadyResumable(payload)) {
            WearDiagnostics.info("oobe_status_ready_resumable peer=" + peerNodeId);
            markSetupWatchReady(peerNodeId);
            return true;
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

    /** {@code STATUS_READY_RESUMABLE_OOBE} (10) in nested {@code zzakd}. */
    static boolean payloadLooksLikeWatchReadyResumable(byte[] payload) {
        if (payload == null) return false;
        for (int i = 0; i < payload.length - 1; i++) {
            if (payload[i] == 0x08 && (payload[i + 1] & 0xFF) == 0x0a) {
                return true;
            }
        }
        return false;
    }

    /**
     * Outbound from companion on /setup/channel — {@code STATUS_START_RESUMABLE_OOBE} (11).
     * microG only logs; does not synthesize inbound status 10.
     */
    public void noteSetupChannelOutbound(String peerNodeId, byte[] payload) {
        if (peerNodeId == null || payload == null || payload.length == 0) return;
        if (!isSetupChannelActive(peerNodeId)) return;
        if (payloadLooksLikeStartResumableOobe(payload)) {
            WearDiagnostics.info("oobe_status_start_resumable peer=" + peerNodeId);
        }
    }

    static boolean payloadLooksLikeStartResumableOobe(byte[] payload) {
        if (payload == null) return false;
        for (int i = 0; i < payload.length - 1; i++) {
            if (payload[i] == 0x08 && (payload[i + 1] & 0xFF) == 0x0b) {
                return true;
            }
        }
        return false;
    }

    void recordSetupChannelDataIn(String peerNodeId, int bytes) {
        if (peerNodeId == null) return;
        int count = setupChannelDataInCount
                .computeIfAbsent(peerNodeId, k -> new AtomicInteger())
                .incrementAndGet();
        WearDiagnostics.info("oobe_setup_channel_data_in_count peer=" + peerNodeId
                + " count=" + count + " lastBytes=" + bytes);
    }

    public static boolean isSetupChannelPath(String path) {
        return SETUP_CHANNEL_PATH.equals(path);
    }

    /** Visible for tests */
    void resetForTests() {
        activeSetupChannels.clear();
        bulkSyncHeldSince.clear();
        awaitingWatchReadySince.clear();
        watchReadyConfirmed.clear();
        bulkBlockLogCounter.set(0);
        setupChannelDataInCount.clear();
        oobePeerId = null;
        oobeStartedAtMs = 0L;
        watchReadyRelease = null;
    }
}