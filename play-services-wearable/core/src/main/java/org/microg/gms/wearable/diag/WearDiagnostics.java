/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

import org.microg.gms.utils.PackageSigningCertificates;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Locale;

/** Structured INFO logging, in-memory ring buffer, and on-disk event log for Wear hardware sessions. */
public final class WearDiagnostics {
    public static final String TAG = "WearDiag";
    private static final int RING_CAPACITY = 200;

    private static final Deque<String> ring = new ArrayDeque<>();
    private static final Object ringLock = new Object();

    private static volatile Context appContext;
    private static volatile WearDiagnosticsLogStore logStore;

    private WearDiagnostics() {}

    public static void ensureInitialized(Context context) {
        if (context == null) return;
        if (appContext != null) return;
        synchronized (WearDiagnostics.class) {
            if (appContext != null) return;
            appContext = context.getApplicationContext();
            logStore = new WearDiagnosticsLogStore(appContext);
            List<String> persisted = logStore.readTail(RING_CAPACITY);
            synchronized (ringLock) {
                for (String line : persisted) {
                    while (ring.size() >= RING_CAPACITY) {
                        ring.removeFirst();
                    }
                    ring.addLast(line);
                }
            }
        }
    }

    public static void logException(String context, Throwable t) {
        if (t == null) return;
        info("wear_exception context=" + context + " type=" + t.getClass().getSimpleName()
                + " msg=" + (t.getMessage() != null ? t.getMessage() : ""));
        Log.w(TAG, "wear_exception " + context, t);
    }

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
        ensureInitialized(context);
        String installedSha1 = safeSha1(context, packageName);
        List<String> sha256s = certSha256HexList(context, packageName);
        StringBuilder sb = new StringBuilder(reason);
        sb.append(" package=").append(packageName);
        sb.append(" peer_sha1=").append(peerSha1Digest);
        sb.append(" installed_sha1=").append(installedSha1);
        sb.append(" cert_sha256=").append(sha256s.isEmpty() ? "" : sha256s.get(0));
        if (sha256s.size() > 1) {
            sb.append(" cert_sha256_all=").append(TextUtils.join(",", sha256s));
        }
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

    public static List<String> copyPersistedLog() {
        WearDiagnosticsLogStore store = logStore;
        if (store == null) return new ArrayList<>();
        return store.readAllLines();
    }

    public static List<String> certSha256HexList(Context context, String packageName) {
        if (context == null || TextUtils.isEmpty(packageName)) return new ArrayList<>();
        ensureInitialized(context);
        List<String> out = new ArrayList<>();
        for (com.google.android.gms.common.internal.CertData cert
                : PackageSigningCertificates.getSigningCertificates(
                context.getPackageManager(), packageName)) {
            String hex = sha256Hex(cert.getBytes());
            if (!hex.isEmpty() && !out.contains(hex)) {
                out.add(hex);
            }
        }
        return out;
    }

    public static String certSha256Hex(Context context, String packageName) {
        List<String> list = certSha256HexList(context, packageName);
        return list.isEmpty() ? "" : list.get(0);
    }

    private static String safeSha1(Context context, String packageName) {
        try {
            List<String> digests = PackageSigningCertificates.getSha1HexDigests(
                    context.getPackageManager(), packageName);
            return digests.isEmpty() ? "" : digests.get(0);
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
        String stamped = System.currentTimeMillis() + " " + line;
        synchronized (ringLock) {
            while (ring.size() >= RING_CAPACITY) {
                ring.removeFirst();
            }
            ring.addLast(stamped);
        }
        WearDiagnosticsLogStore store = logStore;
        if (store != null) {
            store.appendLine(stamped);
        }
    }
}