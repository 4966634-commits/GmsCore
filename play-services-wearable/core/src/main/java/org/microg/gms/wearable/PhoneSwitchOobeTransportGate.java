package org.microg.gms.wearable;

import android.text.TextUtils;

import com.google.android.gms.wearable.ConnectionConfiguration;

import org.microg.gms.wearable.diag.WearDiagnostics;

import static org.microg.gms.wearable.WearableImpl.ROLE_CLIENT;

/**
 * Fix #14: during HeyTap setup / phone-switch OOBE, allow GMS outbound CLIENT despite #13 re-pin defer.
 * Fresh OOBE (no prior watch peer) stays on stock #11/#13 behavior.
 */
public final class PhoneSwitchOobeTransportGate {

    private PhoneSwitchOobeTransportGate() {}

    public static boolean allowsOutboundDuringSetup(WearableImpl wearable, String watchBtAddress) {
        if (wearable == null || TextUtils.isEmpty(watchBtAddress)) {
            return false;
        }
        if (WearDebugPreferences.isPhoneSwitchOobeForceOutbound(wearable.getContext())) {
            WearDiagnostics.info("fix14_phone_switch_oobe_outbound_allowed address=" + watchBtAddress
                    + " reason=debug_force");
            return true;
        }
        if (!OobeCompanionPairingCoordinator.get().isSetupPairingPhase()) {
            return false;
        }
        if (isClientTransportLive(wearable, watchBtAddress)) {
            return false;
        }
        boolean repinKnown = !TextUtils.isEmpty(
                WearRePinDataLayerHelper.getLegacyPrimaryPhoneNodeId(wearable.getContext()))
                || !TextUtils.isEmpty(
                wearable.getClockworkNodePreferences().getPeerNodeId());
        if (!repinKnown) {
            return false;
        }
        WearDiagnostics.info("fix14_phone_switch_oobe_outbound_allowed address=" + watchBtAddress
                + " reason=setup_phase_repin");
        return true;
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
        return false;
    }
}