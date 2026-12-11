/*
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.datalayer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class WearCompanionPeerCertsTest {
    @Test
    public void recognizesOhealthStockPeerSha1() {
        assertTrue(WearCompanionPeerCerts.isKnownWatchPeerSha1(
                "com.heytap.health.international",
                WearCompanionPeerCerts.OHEALTH_INTERNATIONAL_STOCK_SHA1));
        assertFalse(WearCompanionPeerCerts.isKnownWatchPeerSha1(
                "com.heytap.health.international", "deadbeef"));
    }

    @Test
    public void recognizesOhealthWatchDataLayerPeerSha1() {
        assertTrue(WearCompanionPeerCerts.isKnownWatchPeerSha1(
                "com.heytap.health.international",
                WearCompanionPeerCerts.OHEALTH_INTERNATIONAL_WATCH_DATALAYER_SHA1));
        assertTrue(WearCompanionPeerCerts.isKnownWatchPeerSha1(
                "com.heytap.health",
                WearCompanionPeerCerts.OHEALTH_INTERNATIONAL_WATCH_DATALAYER_SHA1));
        assertTrue(WearCompanionPeerCerts.knownWatchPeerSha1ForPackage(
                "com.heytap.health.international").contains(
                WearCompanionPeerCerts.OHEALTH_INTERNATIONAL_WATCH_DATALAYER_SHA1));
    }

    /** Digests probowane przez getDataItemsByUriAsHolder gdy pierwsze zapytanie (installed) zwraca 0. */
    @Test
    public void ohealthKnownDigestsIncludeStockAndWatchDataLayerForFallbackRead() {
        java.util.Set<String> known = WearCompanionPeerCerts.knownWatchPeerSha1ForPackage(
                "com.heytap.health.international");
        assertTrue(known.contains(WearCompanionPeerCerts.OHEALTH_INTERNATIONAL_STOCK_SHA1));
        assertTrue(known.contains(WearCompanionPeerCerts.OHEALTH_INTERNATIONAL_WATCH_DATALAYER_SHA1));
        assertEquals(2, known.size());
    }

    @Test
    public void wireSha1StillUsesStockForInstalledCompanionDigest() {
        assertEquals(WearCompanionPeerCerts.OHEALTH_INTERNATIONAL_STOCK_SHA1,
                WearCompanionPeerCerts.wireSha1ForPeer(
                        "com.heytap.health.international",
                        WearCompanionPeerCerts.OHEALTH_INTERNATIONAL_STOCK_SHA1));
        assertEquals(WearCompanionPeerCerts.OHEALTH_INTERNATIONAL_STOCK_SHA1,
                WearCompanionPeerCerts.wireSha1ForPeer(
                        "com.heytap.health.international",
                        WearCompanionPeerCerts.OHEALTH_INTERNATIONAL_WATCH_DATALAYER_SHA1));
    }

    @Test
    public void wireSha1SpoofsInstalledCompanionDigest() {
        String patched = "aaaabbbbccccddddeeeeffff0000111122223333";
        assertEquals(WearCompanionPeerCerts.OHEALTH_INTERNATIONAL_STOCK_SHA1,
                WearCompanionPeerCerts.wireSha1ForPeer(
                        "com.heytap.health.international", patched));
        assertEquals(patched, WearCompanionPeerCerts.wireSha1ForPeer(
                "com.google.android.gms", patched));
    }
}