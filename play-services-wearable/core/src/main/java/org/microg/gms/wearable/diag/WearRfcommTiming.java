/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/** RFCOMM session timing for hardware handshake analysis. */
public final class WearRfcommTiming {
    private static final ConcurrentHashMap<String, Long> outboundConnectedAtMs =
            new ConcurrentHashMap<>();

    private WearRfcommTiming() {}

    public static void markOutboundConnected(String address) {
        if (address == null) return;
        long now = System.currentTimeMillis();
        outboundConnectedAtMs.put(address, now);
        WearDiagnostics.info("rfcomm_t0 address=" + address + " epoch_ms=" + now);
    }

    public static long msSinceOutboundConnect(String address) {
        Long t0 = outboundConnectedAtMs.get(address);
        if (t0 == null) return -1;
        return System.currentTimeMillis() - t0;
    }

    public static void logSocketEnd(String address, String phase, String detail) {
        long delta = msSinceOutboundConnect(address);
        String line = "rfcomm_socket_eof address=" + address + " phase=" + phase
                + " since_connect_ms=" + delta;
        if (detail != null && !detail.isEmpty()) {
            line += " " + detail;
        }
        WearDiagnostics.info(line);
        if (delta >= 0 && delta < 500) {
            WearDiagnostics.info("rfcomm_fast_close address=" + address + " ms=" + delta
                    + " hint=peer_reject_or_wrong_role");
        }
    }

    public static void clear(String address) {
        if (address != null) outboundConnectedAtMs.remove(address);
    }
}