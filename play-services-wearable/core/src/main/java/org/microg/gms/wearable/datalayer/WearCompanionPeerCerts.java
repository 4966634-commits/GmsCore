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
    /** OHealth 5.1.14 stock APK signing cert (SHA-1) — phone installed_sha1 / getDataItemsByUri queries. */
    public static final String OHEALTH_INTERNATIONAL_STOCK_SHA1 =
            "114b6eca21dd7cacb60148032ebbefc04ff55769";

    /**
     * OHealth data-layer AppKey cited by OnePlus Watch 3 on inbound SetDataItem (same cert SHA-256 as stock).
     * Watch OOBE publishes e.g. {@code /setup/oem_setup_info} under this digest; map to {@link #OHEALTH_INTERNATIONAL_STOCK_SHA1}.
     */
    public static final String OHEALTH_INTERNATIONAL_WATCH_DATALAYER_SHA1 =
            "b58d9a4ce294abe1ab8e577d20233122b1a49199";

    private static final Map<String, Set<String>> KNOWN_WATCH_PEER_SHA1 = new HashMap<>();

    static {
        Set<String> ohealth = new HashSet<>(Arrays.asList(
                OHEALTH_INTERNATIONAL_STOCK_SHA1,
                OHEALTH_INTERNATIONAL_WATCH_DATALAYER_SHA1
        ));
        KNOWN_WATCH_PEER_SHA1.put("com.heytap.health.international", ohealth);
        KNOWN_WATCH_PEER_SHA1.put("com.heytap.health", ohealth);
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
        return known.iterator().next();
    }

    public static Set<String> knownWatchPeerSha1ForPackage(String packageName) {
        Set<String> known = KNOWN_WATCH_PEER_SHA1.get(packageName);
        return known == null ? Collections.<String>emptySet() : Collections.unmodifiableSet(known);
    }

    /** Re-map a locally stored SHA-1 to the digest the watch expects on SetDataItem. */
    public static String wireSha1ForPeer(String packageName, String localStoredSha1) {
        String stock = preferredWireSha1ForPackage(packageName);
        if (stock == null || isEmpty(localStoredSha1)) {
            return localStoredSha1;
        }
        if (WearSignatureDigests.sha1DigestsEqual(localStoredSha1, stock)) {
            return localStoredSha1;
        }
        return stock;
    }

    private static boolean isEmpty(String value) {
        return value == null || value.isEmpty();
    }
}