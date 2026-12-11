/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 *
 * Resolves watch-side app keys to a locally installed package with the same signing certificate
 * (SHA-1 digest used by the Wearable data layer), matching stock GMS behaviour for companions.
 */

package org.microg.gms.wearable.datalayer;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.text.TextUtils;
import org.microg.gms.common.PackageUtils;
import org.microg.gms.utils.PackageSigningCertificates;
import org.microg.gms.wearable.proto.AppKey;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class PeerSignatureMatcher {
    private static final String BIND_LISTENER = "com.google.android.gms.wearable.BIND_LISTENER";

    private final Context context;
    private final Map<String, List<String>> packagesBySha1 = new ConcurrentHashMap<>();
    private volatile long indexBuiltAtMs;

    public PeerSignatureMatcher(Context context) {
        this.context = context.getApplicationContext();
    }

    public boolean matchesInstalled(String packageName, String sha1Digest) {
        if (TextUtils.isEmpty(packageName) || TextUtils.isEmpty(sha1Digest)) return false;
        try {
            return PackageSigningCertificates.matchesAnySha1Digest(
                    context.getPackageManager(), packageName, sha1Digest);
        } catch (Exception e) {
            return false;
        }
    }

    public AppKey resolvePeerAppKey(String sourceNodeId, AppKey rawKey) {
        if (rawKey == null || TextUtils.isEmpty(rawKey.packageName)) return rawKey;
        String digest = rawKey.signatureDigest != null ? rawKey.signatureDigest : "";
        if (matchesInstalled(rawKey.packageName, digest)) {
            return rawKey;
        }
        if (WearCompanionPeerCerts.isKnownWatchPeerSha1(rawKey.packageName, digest)) {
            String installedSha1 = PackageUtils.firstSignatureDigest(context, rawKey.packageName);
            if (!TextUtils.isEmpty(installedSha1)) {
                return new AppKey(rawKey.packageName, installedSha1);
            }
        }
        String alternate = findLocalPackageForSignature(digest, rawKey.packageName);
        if (alternate != null && !alternate.equals(rawKey.packageName)) {
            return new AppKey(alternate, digest);
        }
        return rawKey;
    }

    public String findLocalPackageForSignature(String sha1Digest, String remotePackageHint) {
        if (TextUtils.isEmpty(sha1Digest)) return null;
        refreshIndexIfStale();
        String key = sha1Digest.toLowerCase(Locale.ROOT);
        List<String> candidates = packagesBySha1.get(key);
        if (candidates == null || candidates.isEmpty()) return null;
        if (!TextUtils.isEmpty(remotePackageHint) && candidates.contains(remotePackageHint)) {
            return remotePackageHint;
        }
        for (String pkg : candidates) {
            if (hasWearableListener(pkg)) return pkg;
        }
        return candidates.get(0);
    }

    private boolean hasWearableListener(String packageName) {
        Intent probe = new Intent(BIND_LISTENER);
        probe.setPackage(packageName);
        List<ResolveInfo> services = context.getPackageManager()
                .queryIntentServices(probe, PackageManager.GET_META_DATA);
        return services != null && !services.isEmpty();
    }

    private void refreshIndexIfStale() {
        long now = System.currentTimeMillis();
        if (now - indexBuiltAtMs < 60_000 && !packagesBySha1.isEmpty()) return;
        synchronized (packagesBySha1) {
            if (now - indexBuiltAtMs < 60_000 && !packagesBySha1.isEmpty()) return;
            packagesBySha1.clear();
            int pkgFlags = Build.VERSION.SDK_INT >= 28
                    ? PackageManager.GET_SIGNING_CERTIFICATES
                    : PackageManager.GET_SIGNATURES;
            List<PackageInfo> packages = context.getPackageManager().getInstalledPackages(pkgFlags);
            if (packages == null) return;
            for (PackageInfo pi : packages) {
                for (String sha1 : PackageSigningCertificates.getSha1HexDigests(
                        context.getPackageManager(), pi.packageName)) {
                    packagesBySha1.computeIfAbsent(sha1.toLowerCase(Locale.ROOT),
                            k -> new ArrayList<>()).add(pi.packageName);
                }
            }
            indexBuiltAtMs = now;
        }
    }
}