/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Log;

import org.microg.gms.common.PackageUtils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Locale;

/** Structured INFO logging and in-memory ring buffer for Wear hardware sessions. */
public final class WearDiagnostics {
    public static final String TAG = "WearDiag";
    private static final int RING_CAPACITY = 200;

    private static final Deque<String> ring = new ArrayDeque<>();
    private static final Object ringLock = new Object();

    private WearDiagnostics() {}

    public static void info(String message) {
        Log.i(TAG, message);
        appendRing("I " + message);
    }

    public static void peerConnected(String nodeId, String displayName) {
        info("peer_connected node_id=" + nodeId + " display_name="
                + (displayName != null ? displayName : ""));
    }

    public static void logPeerSignatureIssue(Context context, String reason, String packageName,
            String peerSha1Digest, String nodeId, String nodeDisplay) {
        String installedSha1 = safeSha1(context, packageName);
        String sha256 = certSha256Hex(context, packageName);
        StringBuilder sb = new StringBuilder(reason);
        sb.append(" package=").append(packageName);
        sb.append(" peer_sha1=").append(peerSha1Digest);
        sb.append(" installed_sha1=").append(installedSha1);
        sb.append(" cert_sha256=").append(sha256);
        if (!TextUtils.isEmpty(nodeId)) {
            sb.append(" node_id=").append(nodeId);
        }
        if (!TextUtils.isEmpty(nodeDisplay)) {
            sb.append(" node_display=").append(nodeDisplay);
        }
        info(sb.toString());
    }

    public static void logUnknownMediaSignature(String packageName, String peerSha1, String nodeId) {
        info("unknown_media_signature package=" + packageName + " peer_sha1=" + peerSha1
                + " node_id=" + nodeId + " (add to WearableMediaBridge.MEDIA_SIGNATURES)");
    }

    public static void logDataItemBlocked(String reason, String packageName, String nodeId, String path) {
        info(reason + " package=" + packageName + " node_id=" + nodeId + " path=" + path);
    }

    public static void logAppKeyMapped(String remotePackage, String localPackage, String sha1,
            String nodeId) {
        info("peer_appkey_mapped remote_package=" + remotePackage + " local_package=" + localPackage
                + " sha1=" + sha1 + " node_id=" + nodeId);
    }

    public static List<String> copyRingBuffer() {
        synchronized (ringLock) {
            return new ArrayList<>(ring);
        }
    }

    public static String certSha256Hex(Context context, String packageName) {
        if (context == null || TextUtils.isEmpty(packageName)) return "";
        try {
            PackageInfo info = context.getPackageManager().getPackageInfo(
                    packageName, PackageManager.GET_SIGNATURES);
            if (info.signatures == null || info.signatures.length == 0) return "";
            return sha256Hex(info.signatures[0].toByteArray());
        } catch (PackageManager.NameNotFoundException e) {
            return "";
        }
    }

    private static String safeSha1(Context context, String packageName) {
        try {
            String d = PackageUtils.firstSignatureDigest(context, packageName);
            return d != null ? d : "";
        } catch (Exception e) {
            return "";
        }
    }

    private static String sha256Hex(byte[] data) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(data);
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                sb.append(String.format(Locale.ROOT, "%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            return "";
        }
    }

    private static void appendRing(String line) {
        synchronized (ringLock) {
            while (ring.size() >= RING_CAPACITY) {
                ring.removeFirst();
            }
            ring.addLast(System.currentTimeMillis() + " " + line);
        }
    }
}