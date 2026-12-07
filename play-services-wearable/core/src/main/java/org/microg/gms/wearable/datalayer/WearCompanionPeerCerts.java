/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 *
 * Stock companion signing certificates that a Wear OS watch may cite on the data layer
 * when the phone runs the same package under a different signature (re-sign, sideload, patch).
 * See KnownGooglePackages OHealth entries in play-services-base.
 */

package org.microg.gms.wearable.datalayer;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class WearCompanionPeerCerts {
    /** OHealth 5.1.14 stock (SHA-256 e5bc5bc1…, SHA-1 below) — OnePlus Watch 3 OOBE peer AppKey. */
    public static final String OHEALTH_INTERNATIONAL_STOCK_SHA1 =
            "114b6eca21dd7cacb60148032ebbefc04ff55769";
    /** Second data-layer SHA-1 seen on patched OHealth exports (P60, 2026-12). */
    public static final String OHEALTH_INTERNATIONAL_ALT_SHA1 =
            "b58d9a4ce294abe1ab8e577d20233122b1a49199";
    public static final String GMS_STOCK_SHA1 =
            "38918a453d07199354f8b19af05ec6562ced5788";
    public static final String GMS_SECONDARY_SHA1 =
            "bd32424203e0fb25f36b57e5aa356f9bdd1da998";
    /** Legacy / export-truncated GMS peer key prefix (full SHA-1 unknown on device). */
    public static final String GMS_LEGACY_PEER_SHA1_PREFIX = "3389599b";

    private static final Map<String, Set<String>> KNOWN_WATCH_PEER_SHA1 = new HashMap<>();

    static {
        Set<String> ohealth = new HashSet<>(Arrays.asList(
                OHEALTH_INTERNATIONAL_STOCK_SHA1,
                OHEALTH_INTERNATIONAL_ALT_SHA1
        ));
        KNOWN_WATCH_PEER_SHA1.put("com.heytap.health.international", ohealth);
        KNOWN_WATCH_PEER_SHA1.put("com.heytap.health", ohealth);
        Set<String> gms = new HashSet<>(Arrays.asList(
                GMS_STOCK_SHA1,
                GMS_SECONDARY_SHA1
        ));
        KNOWN_WATCH_PEER_SHA1.put("com.google.android.gms", gms);
    }

    private WearCompanionPeerCerts() {}

    public static boolean isKnownWatchPeerSha1(String packageName, String peerSha1) {
        if (isEmpty(packageName) || isEmpty(peerSha1)) return false;
        Set<String> known = KNOWN_WATCH_PEER_SHA1.get(packageName);
        if (known == null || known.isEmpty()) return false;
        String want = peerSha1.toLowerCase(Locale.ROOT);
        for (String entry : known) {
            if (entry.toLowerCase(Locale.ROOT).equals(want)) return true;
        }
        if ("com.google.android.gms".equals(packageName)
                && want.startsWith(GMS_LEGACY_PEER_SHA1_PREFIX.toLowerCase(Locale.ROOT))) {
            return true;
        }
        return false;
    }

    /**
     * SHA-1 digest to place on the wire toward the watch for a locally stored companion record.
     */
    public static String preferredWireSha1ForPackage(String packageName) {
        Set<String> known = KNOWN_WATCH_PEER_SHA1.get(packageName);
        if (known == null || known.isEmpty()) return null;
        if (known.contains(OHEALTH_INTERNATIONAL_STOCK_SHA1)) {
            return OHEALTH_INTERNATIONAL_STOCK_SHA1;
        }
        if (known.contains(GMS_STOCK_SHA1)) {
            return GMS_STOCK_SHA1;
        }
        return known.iterator().next();
    }

    public static Set<String> knownWatchPeerSha1ForPackage(String packageName) {
        Set<String> known = KNOWN_WATCH_PEER_SHA1.get(packageName);
        return known == null ? Collections.<String>emptySet() : Collections.unmodifiableSet(known);
    }

    /** Re-map a locally stored SHA-1 to the digest the watch expects on SetDataItem. */
    public static String wireSha1ForPeer(String packageName, String localStoredSha1) {
        if (isEmpty(localStoredSha1)) {
            return localStoredSha1;
        }
        if (isOhealthPackage(packageName)) {
            // OPW3 watch-side data layer cites b58d9a4… even when phone OHealth is stock 114b6eca….
            return OHEALTH_INTERNATIONAL_ALT_SHA1;
        }
        String stock = preferredWireSha1ForPackage(packageName);
        if (stock == null) {
            return localStoredSha1;
        }
        if (WearSignatureDigests.sha1DigestsEqual(localStoredSha1, stock)) {
            return localStoredSha1;
        }
        return stock;
    }

    private static boolean isOhealthPackage(String packageName) {
        return "com.heytap.health.international".equals(packageName)
                || "com.heytap.health".equals(packageName);
    }

    private static boolean isEmpty(String value) {
        return value == null || value.isEmpty();
    }
}