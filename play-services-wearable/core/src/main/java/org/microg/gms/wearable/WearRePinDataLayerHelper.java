package org.microg.gms.wearable;

import android.content.Context;
import android.text.TextUtils;

import com.google.android.gms.wearable.ConnectionConfiguration;

import org.microg.gms.wearable.diag.WearDiagnostics;

import static org.microg.gms.wearable.WearableImpl.ROLE_CLIENT;
import static org.microg.gms.wearable.WearableImpl.ROLE_SERVER;

/**
 * OP3 re-pin from OP7 to P60: phone-side Data Layer needs migrating {@code Connect}
 * (legacy phone node id) and often watch-initiated inbound RFCOMM (#6b / fix #8 golden).
 */
public final class WearRePinDataLayerHelper {
    private static final String CW_PREF = "cw_node";
    private static final String KEY_LEGACY_PRIMARY_PHONE_NODE = "legacy_primary_phone_node_id";

    private WearRePinDataLayerHelper() {}

    public static void noteLegacyPrimaryPhoneNodeId(Context context, String nodeId, String reason) {
        if (context == null || TextUtils.isEmpty(nodeId)) return;
        context.getApplicationContext()
                .getSharedPreferences(CW_PREF, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_LEGACY_PRIMARY_PHONE_NODE, nodeId)
                .apply();
        WearDiagnostics.info("fix12_legacy_phone_node_stored node=" + nodeId + " reason=" + reason);
    }

    public static String getLegacyPrimaryPhoneNodeId(Context context) {
        if (context == null) return null;
        String fromDebug = WearDebugPreferences.getLegacyPrimaryPhoneNodeId(context);
        if (!TextUtils.isEmpty(fromDebug)) {
            return fromDebug;
        }
        return context.getApplicationContext()
                .getSharedPreferences(CW_PREF, Context.MODE_PRIVATE)
                .getString(KEY_LEGACY_PRIMARY_PHONE_NODE, null);
    }

    public static void maybeCaptureMigratingFromPeer(Context context, String migratingFromNodeId) {
        if (TextUtils.isEmpty(migratingFromNodeId)) return;
        String existing = getLegacyPrimaryPhoneNodeId(context);
        if (!TextUtils.isEmpty(existing)) return;
        noteLegacyPrimaryPhoneNodeId(context, migratingFromNodeId, "peer_connect");
    }

    public static boolean shouldArmRePinMigration(Context context) {
        if (!OobeCompanionPairingCoordinator.get().isSetupPairingPhase()) {
            return false;
        }
        return !TextUtils.isEmpty(getLegacyPrimaryPhoneNodeId(context));
    }

    public static void maybeApplyRePinMigration(ConnectionConfiguration config, Context context) {
        if (config == null || context == null) return;
        if (!shouldArmRePinMigration(context)) return;
        if (config.role != ROLE_CLIENT && config.role != ROLE_SERVER) return;
        if (config.migrating) return;
        config.migrating = true;
        WearDiagnostics.info("fix12_repin_migrating_enabled address=" + config.address
                + " role=" + config.role + " legacy_phone="
                + getLegacyPrimaryPhoneNodeId(context));
    }

    /** Phone node id of the previous primary (OP7), not the watch peer id. */
    public static String resolveMigratingFromForHandshake(WearableImpl wearable,
            ConnectionConfiguration config) {
        if (wearable == null || config == null || !config.migrating) {
            return null;
        }
        String legacy = getLegacyPrimaryPhoneNodeId(wearable.getContext());
        if (!TextUtils.isEmpty(legacy)) {
            return legacy;
        }
        if (config.role == ROLE_SERVER) {
            return wearable.getClockworkNodePreferences().getPeerNodeId();
        }
        return null;
    }
}