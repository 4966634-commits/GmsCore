/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.datalayer;

import android.text.TextUtils;

import java.util.Locale;

/** Helpers for Wear data-layer SHA-1 certificate digests (hex, lowercase). */
public final class WearSignatureDigests {
    private WearSignatureDigests() {}

    public static boolean sha1DigestsEqual(String a, String b) {
        if (a == null || b == null) return false;
        return a.toLowerCase(Locale.ROOT).equals(b.toLowerCase(Locale.ROOT));
    }

    public static String bytesToHex(byte[] bytes) {
        if (bytes == null) return "";
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(String.format(Locale.ROOT, "%02x", b));
        }
        return sb.toString();
    }

    public static boolean isBlank(String value) {
        return TextUtils.isEmpty(value);
    }
}