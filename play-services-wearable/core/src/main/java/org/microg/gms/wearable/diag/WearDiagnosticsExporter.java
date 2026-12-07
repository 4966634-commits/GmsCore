/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.ParcelUuid;
import android.text.TextUtils;

import androidx.core.content.ContextCompat;

import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.NodeParcelable;

import org.microg.gms.utils.PackageSigningCertificates;
import org.microg.gms.wearable.ClockworkNodePreferences;
import org.microg.gms.wearable.ConfigurationDatabaseHelper;
import org.microg.gms.wearable.NodeDatabaseHelper;
import org.microg.gms.wearable.WearableImpl;
import org.microg.gms.wearable.WearableService;
import org.microg.gms.wearable.WearDebugPreferences;
import org.microg.gms.wearable.core.BuildConfig;
import org.microg.gms.wearable.bluetooth.WearInboundListenDebug;
import org.microg.gms.wearable.bluetooth.WearableBtUuid;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/** Builds a shareable text snapshot for Wear OS hardware debugging. */
public final class WearDiagnosticsExporter {

    private static final String WEAR_BT_UUID = "5e8945b0-9525-11e3-a5e2-0800200c9a66";
    private static final String[] COMPANION_PACKAGES = {
            "com.heytap.health.international",
            "com.heytap.health",
    };
    private static final long SERVICE_WARMUP_MS = 15_000;

    private WearDiagnosticsExporter() {}

    public static void retryBondedWatchConnect(Context context) {
        Context app = context.getApplicationContext();
        WearDiagnostics.ensureInitialized(app);
        org.microg.gms.wearable.bluetooth.WearRfcommHandshakeBackoff.clearAll();
        WearDiagnostics.info("retry_connect_bonded_watch_begin");
        WearRfcommAclMonitor.ensureRegistered(app);
        if (WearDebugPreferences.isInboundListenMode(app)) {
            WearDiagnostics.info("retry_connect_mode=inbound_listen");
            if (ContextCompat.checkSelfPermission(app, Manifest.permission.BLUETOOTH_CONNECT)
                    == PackageManager.PERMISSION_GRANTED) {
                WearInboundListenDebug.startAsync(app, 90_000);
            } else {
                WearDiagnostics.info("retry_connect_inbound_listen_denied permission=BLUETOOTH_CONNECT");
            }
            WearDiagnostics.info("retry_connect_bonded_watch_end inbound_listen=started");
            return;
        }
        WearableImpl wearable = WearableService.ensureInitialized(app, SERVICE_WARMUP_MS);
        if (wearable != null) {
            wearable.provisionBondedWearWatches("ui_retry_bonded_watch");
        } else {
            WearableServiceInitStatus.setLastError("retry: no WearableImpl after warmup");
        }
        WearDiagnostics.info("retry_connect_bonded_watch_end wearable_active=" + (wearable != null));
    }

    public static File export(Context context) throws IOException {
        Context app = context.getApplicationContext();
        WearDiagnostics.ensureInitialized(app);
        WearableImpl wearable = WearableService.ensureInitialized(app, SERVICE_WARMUP_MS);

        File outDir = new File(app.getCacheDir(), "wear_diag");
        if (!outDir.exists() && !outDir.mkdirs()) {
            throw new IOException("Cannot create " + outDir);
        }
        String stamp = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
        File out = new File(outDir, "wear-diagnostics-" + stamp + ".txt");

        StringBuilder sb = new StringBuilder(24_576);
        sb.append("microG Wear OS diagnostics\n");
        sb.append("generated: ").append(stamp).append('\n');
        sb.append("gms_build_git_sha: ").append(BuildConfig.WEAR_BUILD_GIT_SHA).append('\n');
        try {
            sb.append("gms_version_name: ")
                    .append(app.getPackageManager().getPackageInfo(app.getPackageName(), 0).versionName)
                    .append('\n');
        } catch (PackageManager.NameNotFoundException ignored) {
        }
        sb.append("gms_package: ").append(app.getPackageName()).append('\n');
        WearableServiceInitStatus.ensureInitialized(app);
        WearableServiceInitStatus.WearableImplActive serviceState =
                WearableServiceInitStatus.queryActiveWearable(app);
        sb.append("wearable_service_live_in_process: ").append(serviceState.live).append('\n');
        sb.append("wearable_service_persisted: ").append(serviceState.persistedStatus)
                .append(" success_at_ms=").append(serviceState.initSuccessAtMs).append('\n');
        sb.append("wearable_service_active: ")
                .append(WearableServiceInitStatus.isServiceInitializedForExport(app))
                .append('\n');
        sb.append("wear_debug_ukey2_before_connect: ")
                .append(WearDebugPreferences.isUkey2BeforeConnect(app))
                .append('\n');
        sb.append("wear_debug_skip_handshake_peek: ")
                .append(WearDebugPreferences.isSkipHandshakePeek(app))
                .append('\n');
        sb.append("wear_debug_inbound_listen_mode: ")
                .append(WearDebugPreferences.isInboundListenMode(app))
                .append('\n');
        sb.append("\n--- Fresh OOBE pairing (see play-services-wearable/core/OOBE-PAIRING-READINESS.md) ---\n");
        sb.append("watch_logcat: adb -s H631104000083F1E01L3 logcat -v time BluetoothServer:V "
                + "WearableService:V *:S\n");
        sb.append("phone_logcat: adb logcat -v time WearDiag:I WearConnectHandshake:D Ukey2:I *:S\n");
        sb.append("oobe_debug_defaults: ukey2=OFF skip_peek=OFF inbound_listen=OFF\n");
        sb.append("export_grep_oobe: oobe_heytap_watch_status oobe_setup_sync_marker "
                + "oobe_oem_setup_info_in ohealth_data_in ohealth_msg_in ohealth_api_acceptTerms "
                + "handshake_preamble oobe_forced_peek oobe_wait_peer_connect handshake_oobe_wait_peer "
                + "peer_first_connect handshake_inbound connect_inbound handshake_local_identity "
                + "rfcomm_open_ok secure_sdp rfcomm_outbound_deferred_oobe "
                + "rfcomm_outbound_defer_wait rfcomm_outbound_defer_cleared "
                + "heytap_rfcomm_probe rfcomm_wear_uuid_not_advertised oobe_rfcomm_prep "
                + "wear_service_foreground_started "
                + "rfcomm_inbound_server_listen rfcomm_fast_close rfcomm_socket_eof "
                + "peer_appkey_mapped\n");
        sb.append("pairing_playbook: play-services-wearable/core/PAIRING-OWNER-CAPTURE.md\n");
        sb.append('\n');

        WearPermissionSnapshot.appendTo(sb, app);

        ClockworkNodePreferences prefs = new ClockworkNodePreferences(app);
        sb.append("local_node_id: ").append(prefs.getLocalNodeId()).append('\n');
        sb.append("peer_node_id: ").append(prefs.getPeerNodeId()).append('\n');
        sb.append('\n');

        if (wearable != null) {
            appendLiveNodes(sb, wearable);
        } else {
            sb.append("--- Connected nodes ---\n");
            sb.append("(WearableService did not finish init within ").append(SERVICE_WARMUP_MS)
                    .append("ms; configs/DB/bonded devices below are still valid.)\n\n");
        }

        appendConfigurationsFromDb(sb, app);
        appendConfigAddressBondState(sb, app);
        appendBondedBluetooth(sb, app);
        appendCompanionPackages(sb, app);
        appendAppKeysFromDb(sb, app);
        appendCapabilityDataItemsFromDb(sb, app);

        sb.append("--- WearDiag persisted log ---\n");
        List<String> persisted = WearDiagnostics.copyPersistedLog();
        if (persisted.isEmpty()) {
            sb.append("(no persisted WearDiag events yet)\n");
        } else {
            for (String line : persisted) {
                sb.append(line).append('\n');
            }
        }
        sb.append('\n');

        sb.append("--- WearDiag in-memory ring (last events this process) ---\n");
        for (String line : WearDiagnostics.copyRingBuffer()) {
            sb.append(line).append('\n');
        }
        sb.append('\n');

        sb.append("--- logcat ---\n");
        sb.append("(skipped: without root, apps usually see only their own process; ")
                .append("use WearDiag persisted log + adb logcat WearDiag:I on a debug build instead.)\n");

        try (FileOutputStream fos = new FileOutputStream(out)) {
            fos.write(sb.toString().getBytes(StandardCharsets.UTF_8));
        }
        WearDiagnostics.info("wear_diag_export file=" + out.getName()
                + " wearable_active=" + (wearable != null));
        return out;
    }

    private static void appendLiveNodes(StringBuilder sb, WearableImpl wearable) {
        sb.append("--- Connected nodes (live) ---\n");
        for (NodeParcelable node : wearable.getConnectedNodesParcelableList()) {
            sb.append("node id=").append(node.getId())
                    .append(" display=").append(node.getDisplayName()).append('\n');
        }
        sb.append('\n');
    }

    private static void appendConfigurationsFromDb(StringBuilder sb, Context app) {
        sb.append("--- Connection configurations (database) ---\n");
        ConfigurationDatabaseHelper db = new ConfigurationDatabaseHelper(app);
        try {
            for (ConnectionConfiguration cfg : db.getAllConfigurations()) {
                sb.append("name=").append(cfg.name)
                        .append(" addr=").append(cfg.address)
                        .append(" type=").append(cfg.type)
                        .append(" role=").append(cfg.role)
                        .append(" enabled=").append(cfg.enabled)
                        .append(" nodeId=").append(cfg.nodeId)
                        .append(" peerNodeId=").append(cfg.peerNodeId)
                        .append(" connected=").append(cfg.connected)
                        .append(" pkg=").append(cfg.packageName)
                        .append('\n');
            }
        } finally {
            db.close();
        }
        sb.append('\n');
    }

    private static void appendConfigAddressBondState(StringBuilder sb, Context app) {
        sb.append("--- Config watch addresses (bond at export time) ---\n");
        if (ContextCompat.checkSelfPermission(app, Manifest.permission.BLUETOOTH_CONNECT)
                != PackageManager.PERMISSION_GRANTED) {
            sb.append("(BLUETOOTH_CONNECT not granted)\n\n");
            return;
        }
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        if (adapter == null) {
            sb.append("(no Bluetooth adapter)\n\n");
            return;
        }
        ConfigurationDatabaseHelper db = new ConfigurationDatabaseHelper(app);
        try {
            java.util.HashSet<String> seen = new java.util.HashSet<>();
            for (ConnectionConfiguration cfg : db.getAllConfigurations()) {
                if (TextUtils.isEmpty(cfg.address) || !seen.add(cfg.address.toUpperCase(Locale.ROOT))) {
                    continue;
                }
                try {
                    BluetoothDevice device = adapter.getRemoteDevice(cfg.address);
                    sb.append("config_addr=").append(cfg.address)
                            .append(" bond_state=").append(device.getBondState())
                            .append(" name=").append(device.getName())
                            .append(" wear_uuid_advertised=")
                            .append(WearableBtUuid.hasWearServiceUuid(device))
                            .append('\n');
                } catch (IllegalArgumentException e) {
                    sb.append("config_addr=").append(cfg.address).append(" (invalid)\n");
                }
            }
        } finally {
            db.close();
        }
        sb.append('\n');
    }

    private static void appendBondedBluetooth(StringBuilder sb, Context app) {
        sb.append("--- Bonded Bluetooth devices ---\n");
        if (ContextCompat.checkSelfPermission(app, Manifest.permission.BLUETOOTH_CONNECT)
                != PackageManager.PERMISSION_GRANTED) {
            sb.append("(BLUETOOTH_CONNECT not granted)\n\n");
            return;
        }
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        if (adapter == null) {
            sb.append("(no Bluetooth adapter)\n\n");
            return;
        }
        Set<BluetoothDevice> bonded = adapter.getBondedDevices();
        if (bonded == null || bonded.isEmpty()) {
            sb.append("(no bonded devices)\n\n");
            return;
        }
        for (BluetoothDevice device : bonded) {
            sb.append("name=").append(device.getName())
                    .append(" address=").append(device.getAddress())
                    .append(" bond_state=").append(device.getBondState())
                    .append(" uuid_cache_empty=")
                    .append(WearableBtUuid.isUuidCacheEmpty(device.getUuids()))
                    .append(" wear_uuid_advertised=")
                    .append(WearableBtUuid.hasWearServiceUuid(device))
                    .append(" wear_rfcomm_candidate=")
                    .append(WearableBtUuid.shouldAttemptWearRfcomm(device))
                    .append('\n');
            ParcelUuid[] uuids = device.getUuids();
            if (uuids != null && uuids.length > 0) {
                sb.append("  uuids:");
                for (ParcelUuid uuid : uuids) {
                    sb.append(' ').append(uuid != null ? uuid.getUuid() : "null");
                }
                sb.append('\n');
            } else {
                sb.append("  uuids: (none cached — run SDP after bond)\n");
            }
        }
        sb.append("expected_wearable_bt_uuid: ").append(WEAR_BT_UUID).append('\n');
        sb.append('\n');
    }

    private static void appendCompanionPackages(StringBuilder sb, Context app) {
        sb.append("--- Phone companion packages (installed + signing certs) ---\n");
        PackageManager pm = app.getPackageManager();
        for (String pkg : COMPANION_PACKAGES) {
            try {
                pm.getPackageInfo(pkg, 0);
                List<String> sha256 = WearDiagnostics.certSha256HexList(app, pkg);
                List<String> sha1 = PackageSigningCertificates.getSha1HexDigests(pm, pkg);
                sb.append("package=").append(pkg).append(" installed=true");
                sb.append(" version=").append(
                        pm.getPackageInfo(pkg, 0).versionName);
                sb.append(" sha1=").append(TextUtils.join("|", sha1));
                sb.append(" sha256=").append(TextUtils.join("|", sha256));
                sb.append('\n');
            } catch (PackageManager.NameNotFoundException e) {
                sb.append("package=").append(pkg).append(" installed=false\n");
            }
        }
        sb.append('\n');
    }

    private static void appendAppKeysFromDb(StringBuilder sb, Context app) {
        sb.append("--- Data layer app keys (database) ---\n");
        NodeDatabaseHelper db = new NodeDatabaseHelper(app);
        Cursor cursor = db.getReadableDatabase().rawQuery(
                "SELECT DISTINCT packageName, signatureDigest FROM appkeys ORDER BY packageName",
                null);
        if (cursor != null) {
            try {
                while (cursor.moveToNext()) {
                    String pkg = cursor.getString(0);
                    String sha1 = cursor.getString(1);
                    List<String> sha256 = WearDiagnostics.certSha256HexList(app, pkg);
                    sb.append("package=").append(pkg)
                            .append(" data_layer_sha1=").append(sha1)
                            .append(" installed_sha256=").append(TextUtils.join("|", sha256))
                            .append('\n');
                }
            } finally {
                cursor.close();
            }
        }
        db.close();
        sb.append('\n');
    }

    private static void appendCapabilityDataItemsFromDb(StringBuilder sb, Context app) {
        sb.append("--- Capability data items (database) ---\n");
        NodeDatabaseHelper db = new NodeDatabaseHelper(app);
        Cursor cursor = db.getReadableDatabase().rawQuery(
                "SELECT d.host, d.path, a.packageName, a.signatureDigest FROM dataitems d "
                        + "JOIN appkeys a ON d.appkeys_id = a._id "
                        + "WHERE d.deleted = 0 AND d.path LIKE '/capabilities/%' "
                        + "ORDER BY d.path LIMIT 200",
                null);
        if (cursor != null) {
            try {
                while (cursor.moveToNext()) {
                    sb.append("host=").append(cursor.getString(0))
                            .append(" path=").append(cursor.getString(1))
                            .append(" package=").append(cursor.getString(2))
                            .append(" sha1=").append(cursor.getString(3))
                            .append('\n');
                }
            } finally {
                cursor.close();
            }
        }
        db.close();
        sb.append('\n');
    }
}