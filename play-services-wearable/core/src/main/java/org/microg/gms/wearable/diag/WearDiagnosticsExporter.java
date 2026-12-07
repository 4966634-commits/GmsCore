/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;

import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.NodeParcelable;

import org.microg.gms.wearable.WearableImpl;
import org.microg.gms.wearable.WearableService;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** Builds a shareable text snapshot for Wear OS hardware debugging. */
public final class WearDiagnosticsExporter {

    private static final String[] LOGCAT_TAGS = {
            "WearDiag:I", "GmsWear:I", "GmsWearSvcImpl:I", "GmsWearSvc:D",
            "WearableImpl:D", "WearMediaBridge:I", "TrustedPeersService:I"
    };

    private WearDiagnosticsExporter() {}

    public static File export(Context context) throws IOException {
        Context app = context.getApplicationContext();
        File outDir = new File(app.getCacheDir(), "wear_diag");
        if (!outDir.exists() && !outDir.mkdirs()) {
            throw new IOException("Cannot create " + outDir);
        }
        String stamp = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
        File out = new File(outDir, "wear-diagnostics-" + stamp + ".txt");

        StringBuilder sb = new StringBuilder(16_384);
        sb.append("microG Wear OS diagnostics\n");
        sb.append("generated: ").append(stamp).append('\n');
        sb.append("gms_package: ").append(app.getPackageName()).append('\n');
        sb.append('\n');

        WearableImpl wearable = WearableService.getActiveWearableOrNull();
        if (wearable == null) {
            sb.append("(WearableService not running — open OHealth pairing or a Wear client first.)\n\n");
        } else {
            appendNodes(sb, wearable);
            appendConfigurations(sb, wearable);
            appendAppKeys(sb, wearable);
            appendCapabilityDataItems(sb, wearable);
        }

        sb.append("--- WearDiag ring buffer (last events) ---\n");
        for (String line : WearDiagnostics.copyRingBuffer()) {
            sb.append(line).append('\n');
        }
        sb.append('\n');

        sb.append("--- logcat tail (filtered) ---\n");
        sb.append(readLogcatTail());

        try (FileOutputStream fos = new FileOutputStream(out)) {
            fos.write(sb.toString().getBytes(StandardCharsets.UTF_8));
        }
        return out;
    }

    private static void appendNodes(StringBuilder sb, WearableImpl wearable) {
        sb.append("--- Connected nodes ---\n");
        sb.append("local_node_id: ").append(wearable.getLocalNodeId()).append('\n');
        for (NodeParcelable node : wearable.getConnectedNodesParcelableList()) {
            sb.append("node id=").append(node.getId())
                    .append(" display=").append(node.getDisplayName()).append('\n');
        }
        sb.append('\n');
    }

    private static void appendConfigurations(StringBuilder sb, WearableImpl wearable) {
        sb.append("--- Connection configurations ---\n");
        for (ConnectionConfiguration cfg : wearable.getConfigurations()) {
            sb.append("name=").append(cfg.name)
                    .append(" addr=").append(cfg.address)
                    .append(" nodeId=").append(cfg.nodeId)
                    .append(" peerNodeId=").append(cfg.peerNodeId)
                    .append(" connected=").append(cfg.connected)
                    .append(" pkg=").append(cfg.packageName)
                    .append('\n');
        }
        sb.append('\n');
    }

    private static void appendAppKeys(StringBuilder sb, WearableImpl wearable) {
        sb.append("--- Data layer app keys (peer packages + cert digests) ---\n");
        Context ctx = wearable.getContext();
        Cursor cursor = wearable.getNodeDatabase().getReadableDatabase().rawQuery(
                "SELECT DISTINCT packageName, signatureDigest FROM appkeys ORDER BY packageName",
                null);
        if (cursor != null) {
            try {
                while (cursor.moveToNext()) {
                    String pkg = cursor.getString(0);
                    String sha1 = cursor.getString(1);
                    String sha256 = WearDiagnostics.certSha256Hex(ctx, pkg);
                    sb.append("package=").append(pkg)
                            .append(" data_layer_sha1=").append(sha1)
                            .append(" cert_sha256=").append(sha256)
                            .append('\n');
                }
            } finally {
                cursor.close();
            }
        }
        sb.append('\n');
    }

    private static void appendCapabilityDataItems(StringBuilder sb, WearableImpl wearable) {
        sb.append("--- Capability data items ---\n");
        Cursor cursor = wearable.getNodeDatabase().getReadableDatabase().rawQuery(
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
        sb.append('\n');
    }

    private static String readLogcatTail() {
        StringBuilder log = new StringBuilder();
        try {
            String filter = TextUtils.join(" ", LOGCAT_TAGS);
            Process p = Runtime.getRuntime().exec(new String[]{
                    "logcat", "-d", "-t", "200", filter});
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    log.append(line).append('\n');
                }
            }
            p.waitFor();
        } catch (Exception e) {
            log.append("(logcat unavailable: ").append(e.getMessage()).append(")\n");
        }
        return log.toString();
    }
}