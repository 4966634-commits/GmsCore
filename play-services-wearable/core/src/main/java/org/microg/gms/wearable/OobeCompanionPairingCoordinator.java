package org.microg.gms.wearable;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.wearable.ConnectionConfiguration;

import org.microg.gms.wearable.diag.WearDiagnostics;

import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/**
 * OHealth / Wear Companion SDK tears down {@code WearProxyService} during the first BT bond
 * (SSP confirm) and restarts it after {@code BOND_BONDED}. That window fails if GMS cold-starts
 * or floods the companion binder while HeyTap OAF is still registering agents in {@code :transport}.
 */
public final class OobeCompanionPairingCoordinator {

    public static final String HEYTAP_HEALTH_INTL = "com.heytap.health.international";

    private static final long SETUP_WINDOW_MS = 10 * 60 * 1000L;
    private static final long POST_INSTALL_WARMUP_MS = 5 * 60 * 1000L;

    private static final OobeCompanionPairingCoordinator INSTANCE = new OobeCompanionPairingCoordinator();

    private final AtomicBoolean companionSetupActive = new AtomicBoolean(false);
    private final AtomicLong setupMarkedAtMs = new AtomicLong(0L);
    private final AtomicLong lastCompanionBindMs = new AtomicLong(0L);
    private final AtomicLong lastPackageWarmupMs = new AtomicLong(0L);

    private OobeCompanionPairingCoordinator() {}

    public static OobeCompanionPairingCoordinator get() {
        return INSTANCE;
    }

    public static boolean isHeytapCompanion(String packageName) {
        return HEYTAP_HEALTH_INTL.equals(packageName);
    }

    public void notePackageWarmup(String source) {
        lastPackageWarmupMs.set(System.currentTimeMillis());
    }

    public void noteCompanionWearBind(String packageName) {
        if (!isHeytapCompanion(packageName)) return;
        long now = System.currentTimeMillis();
        lastCompanionBindMs.set(now);
        if (withinPostInstallWarmup(now)) {
            companionSetupActive.set(true);
            setupMarkedAtMs.compareAndSet(0L, now);
        }
    }

    public void noteSetupTelemetry(String counterName) {
        if (counterName == null) return;
        String lower = counterName.toLowerCase(Locale.US);
        if (!lower.contains("proxy-service") && !lower.contains("setup")) return;
        long now = System.currentTimeMillis();
        companionSetupActive.set(true);
        setupMarkedAtMs.set(now);
    }

    public boolean isSetupPairingPhase() {
        if (!companionSetupActive.get()) return withinPostInstallWarmup(System.currentTimeMillis());
        long marked = setupMarkedAtMs.get();
        if (marked <= 0) return false;
        return System.currentTimeMillis() - marked < SETUP_WINDOW_MS;
    }

    public boolean shouldDeferDeleteDataItems(Uri uri, String callerPackage) {
        if (uri == null) return false;
        return shouldDeferDeletePath(uri.toString(), callerPackage);
    }

    boolean shouldDeferDeletePath(String uriString, String callerPackage) {
        if (!isHeytapCompanion(callerPackage) || uriString == null) return false;
        if (!isSetupPairingPhase()) return false;
        return uriString.contains("/bridger/") || uriString.contains("stream_item");
    }

    public void warmupConnectionTransport(WearableImpl wearable, ConnectionConfiguration config,
            String callerPackage, String reason) {
        if (wearable == null || config == null || config.address == null) return;
        if (config.type != WearableImpl.TYPE_BLUETOOTH_RFCOMM && config.type != 5) return;
        if (config.role == WearableImpl.ROLE_SERVER) {
            wearable.ensureInboundServerForWatch(config.address, callerPackage,
                    reason + "_server");
        } else if (config.role == WearableImpl.ROLE_CLIENT
                && TextUtils.isEmpty(config.peerNodeId)) {
            wearable.ensureInboundServerForWatch(config.address, callerPackage,
                    reason + "_wear_proxy");
        }
        if (config.role == WearableImpl.ROLE_CLIENT) {
            armGoogleWearDataLayerOutbound(wearable, config, callerPackage, reason);
        }
        if (isHeytapCompanion(callerPackage)) {
            companionSetupActive.set(true);
            setupMarkedAtMs.compareAndSet(0L, System.currentTimeMillis());
        }
    }

    /**
     * Fix #11b: OHealth often registers only ROLE_SERVER on re-pin; Data Layer still needs
     * phone ROLE_CLIENT outbound to the same watch MAC (OP7 golden dual transport).
     */
    void armGoogleWearDataLayerOutbound(WearableImpl wearable, ConnectionConfiguration config,
            String callerPackage, String reason) {
        if (wearable == null || config == null || TextUtils.isEmpty(config.address)) {
            return;
        }
        if (RePinTransportPolicy.suppressArmOutboundOnPutConfig(wearable, config, callerPackage)) {
            return;
        }
        String outboundReason = reason + "_outbound";
        WearDiagnostics.info("api_putConfig_outbound address=" + config.address
                + " config_role=" + config.role + " trigger=" + reason);
        wearable.ensureOutboundSecureRfcomm(config.address, callerPackage, outboundReason);
    }

    private boolean withinPostInstallWarmup(long now) {
        long warm = lastPackageWarmupMs.get();
        return warm > 0 && now - warm < POST_INSTALL_WARMUP_MS;
    }

    void resetForTests() {
        companionSetupActive.set(false);
        setupMarkedAtMs.set(0L);
        lastCompanionBindMs.set(0L);
        lastPackageWarmupMs.set(0L);
    }
}