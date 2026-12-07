/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import android.text.TextUtils;

import org.microg.gms.wearable.diag.WearDiagnostics;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/**
 * During WearSetup {@code WatchConnectionStep}, prefer watch-initiated RFCOMM while the phone
 * ROLE_SERVER socket is listening; defer aggressive outbound CLIENT dials briefly.
 */
public final class WearOobeOutboundGate {
    private static final long DEFAULT_DEFER_MS = 18_000L;
    private static final ConcurrentHashMap<String, Long> deferUntilEpochMs =
            new ConcurrentHashMap<>();

    private WearOobeOutboundGate() {}

    public static void deferOutboundForOobe(String address, String reason) {
        deferOutboundForOobe(address, DEFAULT_DEFER_MS, reason);
    }

    public static void deferOutboundForOobe(String address, long deferMs, String reason) {
        if (TextUtils.isEmpty(address) || deferMs <= 0) return;
        long until = System.currentTimeMillis() + deferMs;
        deferUntilEpochMs.put(normalize(address), until);
        WearDiagnostics.info("rfcomm_outbound_deferred_oobe address=" + address + " defer_ms="
                + deferMs + " reason=" + reason);
    }

    public static void clearDefer(String address, String reason) {
        if (TextUtils.isEmpty(address)) return;
        if (deferUntilEpochMs.remove(normalize(address)) != null) {
            WearDiagnostics.info("rfcomm_outbound_defer_cleared address=" + address + " reason="
                    + reason);
        }
    }

    /** @return milliseconds to wait before outbound; 0 if not deferred. */
    public static long remainingDeferMs(String address) {
        if (TextUtils.isEmpty(address)) return 0;
        Long until = deferUntilEpochMs.get(normalize(address));
        if (until == null) return 0;
        long remain = until - System.currentTimeMillis();
        if (remain <= 0) {
            deferUntilEpochMs.remove(normalize(address));
            return 0;
        }
        return remain;
    }

    private static String normalize(String address) {
        return address.toLowerCase(Locale.ROOT);
    }
}