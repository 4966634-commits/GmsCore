package org.microg.gms.wearable;

import android.text.TextUtils;

import com.google.android.gms.wearable.ConnectionConfiguration;

import org.microg.gms.wearable.diag.WearDiagnostics;

import static org.microg.gms.wearable.WearableImpl.ROLE_CLIENT;

/**
 * Fix #13: during re-pin (watch still bound to another phone's DL primary), prefer inbound
 * RFCOMM like build {@code 7bb57482}; fresh OOBE (no stored watch peer, no legacy phone node) unchanged.
 */
public final class RePinTransportPolicy {

    private RePinTransportPolicy() {}

    public static boolean isRePinScenario(WearableImpl wearable, String watchBtAddress) {
        if (wearable == null || TextUtils.isEmpty(watchBtAddress)) {
            return false;
        }
        if (isClientTransportLive(wearable, watchBtAddress)) {
            return false;
        }
        if (!TextUtils.isEmpty(
                WearRePinDataLayerHelper.getLegacyPrimaryPhoneNodeId(wearable.getContext()))) {
            return true;
        }
        String watchPeerNodeId = wearable.getClockworkNodePreferences().getPeerNodeId();
        if (TextUtils.isEmpty(watchPeerNodeId)) {
            return false;
        }
        return OobeCompanionPairingCoordinator.get().isSetupPairingPhase()
                || hasDisconnectedClientConfig(wearable, watchBtAddress);
    }

    public static boolean suppressArmOutboundOnPutConfig(WearableImpl wearable,
            ConnectionConfiguration config, String callerPackage) {
        if (wearable == null || config == null || TextUtils.isEmpty(config.address)) {
            return false;
        }
        if (PhoneSwitchOobeTransportGate.allowsOutboundDuringSetup(wearable, config.address)) {
            return false;
        }
        if (!isRePinScenario(wearable, config.address)) {
            return false;
        }
        if (config.role == WearableImpl.ROLE_SERVER) {
            WearDiagnostics.info("fix13_defer_outbound address=" + config.address
                    + " role=server reason=repin_inbound_first");
            return true;
        }
        if (config.role == ROLE_CLIENT
                && !org.microg.gms.wearable.bluetooth.WearRfcommOutboundDefer
                        .hasInboundAcceptForWatch(config.address)) {
            if (wearable.getAccountMatchCompanionService().isActiveForAddress(config.address)) {
                return false;
            }
            WearDiagnostics.info("fix13_defer_outbound address=" + config.address
                    + " role=client reason=await_watch_inbound");
            return true;
        }
        return false;
    }

    private static boolean isClientTransportLive(WearableImpl wearable, String watchBtAddress) {
        ConnectionConfiguration client =
                wearable.getConfigurationByAddressAndRole(watchBtAddress, ROLE_CLIENT);
        if (client != null && client.connected) {
            return true;
        }
        if (client != null && !TextUtils.isEmpty(client.peerNodeId)) {
            if (wearable.getActiveConnections().containsKey(client.peerNodeId)) {
                return true;
            }
        }
        for (String peerId : wearable.getActiveConnections().keySet()) {
            ConnectionConfiguration byPeer = wearable.getConfigurationByPeerNodeId(peerId);
            if (byPeer != null && watchBtAddress.equalsIgnoreCase(byPeer.address)
                    && byPeer.role == ROLE_CLIENT && byPeer.connected) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasDisconnectedClientConfig(WearableImpl wearable,
            String watchBtAddress) {
        ConnectionConfiguration client =
                wearable.getConfigurationByAddressAndRole(watchBtAddress, ROLE_CLIENT);
        return client != null && !client.connected;
    }
}