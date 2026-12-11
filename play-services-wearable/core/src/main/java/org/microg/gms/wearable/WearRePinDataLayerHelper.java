package org.microg.gms.wearable;

import android.content.Context;
import android.text.TextUtils;

import com.google.android.gms.wearable.ConnectionConfiguration;

import org.microg.gms.wearable.diag.WearDiagnostics;

import static org.microg.gms.wearable.WearableImpl.ROLE_CLIENT;
import static org.microg.gms.wearable.WearableImpl.ROLE_SERVER;

/**
 * Fix #13: re-pin Connect uses {@code migrating=true} with legacy primary <em>phone</em> node id
 * (from peer handshake, not hardcoded).
 */
public final class WearRePinDataLayerHelper {
    private static final String CW_PREF = "cw_node";
    private static final String KEY_LEGACY_PRIMARY_PHONE_NODE = "legacy_primary_phone_node_id";

    private WearRePinDataLayerHelper() {}

    public static void noteLegacyPrimaryPhoneNodeId(Context context, String nodeId, String reason) {
        if (context == null || TextUtils.isEmpty(nodeId)) return;
        String watchPeer = new ClockworkNodePreferences(context).getPeerNodeId();
        if (nodeId.equals(watchPeer)) {
            return;
        }
        context.getApplicationContext()
                .getSharedPreferences(CW_PREF, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_LEGACY_PRIMARY_PHONE_NODE, nodeId)
                .apply();
        WearDiagnostics.info("fix13_legacy_phone_node_stored node=" + nodeId + " reason=" + reason);
    }

    public static String getLegacyPrimaryPhoneNodeId(Context context) {
        if (context == null) return null;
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

    public static void maybeApplyRePinMigration(ConnectionConfiguration config, Context context,
            WearableImpl wearable) {
        if (config == null || context == null || wearable == null) return;
        if (config.migrating) return;
        if (config.role != ROLE_CLIENT && config.role != ROLE_SERVER) return;
        boolean phoneSwitchSetup = PhoneSwitchOobeTransportGate.allowsOutboundDuringSetup(
                wearable, config.address);
        if (!RePinTransportPolicy.isRePinScenario(wearable, config.address)
                && !phoneSwitchSetup) {
            return;
        }
        if (TextUtils.isEmpty(getLegacyPrimaryPhoneNodeId(context)) && !phoneSwitchSetup) {
            return;
        }
        config.migrating = true;
        WearDiagnostics.info("fix13_repin_migrating_enabled address=" + config.address
                + " role=" + config.role + " legacy_phone="
                + getLegacyPrimaryPhoneNodeId(context));
    }

    /** Phone node id of the previous primary handset, never the watch peer id. */
    public static String resolveMigratingFromForHandshake(WearableImpl wearable,
            ConnectionConfiguration config) {
        if (wearable == null || config == null || !config.migrating) {
            return null;
        }
        String legacy = getLegacyPrimaryPhoneNodeId(wearable.getContext());
        if (!TextUtils.isEmpty(legacy)) {
            return legacy;
        }
        return null;
    }
}