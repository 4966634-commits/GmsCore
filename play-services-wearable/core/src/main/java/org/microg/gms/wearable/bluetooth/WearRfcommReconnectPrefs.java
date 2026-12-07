/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/** Per-address RFCOMM open preferences after ACL drop / secure read failures. */
public final class WearRfcommReconnectPrefs {
    private static final ConcurrentHashMap<String, Boolean> PREFER_INSECURE_OPEN = new ConcurrentHashMap<>();

    private WearRfcommReconnectPrefs() {}

    public static boolean preferInsecureOpenFirst(String address) {
        if (address == null) return false;
        return Boolean.TRUE.equals(PREFER_INSECURE_OPEN.get(address.toLowerCase(Locale.ROOT)));
    }

    public static void markPreferInsecureAfterTransportFailure(String address) {
        if (address == null) return;
        PREFER_INSECURE_OPEN.put(address.toLowerCase(Locale.ROOT), true);
    }

    public static void clear(String address) {
        if (address == null) return;
        PREFER_INSECURE_OPEN.remove(address.toLowerCase(Locale.ROOT));
    }
}