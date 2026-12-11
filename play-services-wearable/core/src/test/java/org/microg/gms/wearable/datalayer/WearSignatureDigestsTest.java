/*
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.datalayer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class WearSignatureDigestsTest {
    @Test public void normalizesSha1Case() {
        assertTrue(WearSignatureDigests.sha1DigestsEqual("AbCd", "abcd"));
        assertFalse(WearSignatureDigests.sha1DigestsEqual("abcd", "abce"));
    }

    @Test public void hexEncoding() {
        assertEquals("0102", WearSignatureDigests.bytesToHex(new byte[]{1, 2}));
    }
}