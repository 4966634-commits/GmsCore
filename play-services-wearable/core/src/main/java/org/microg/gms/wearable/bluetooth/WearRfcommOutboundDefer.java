/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import org.microg.gms.wearable.diag.WearDiagnostics;

import java.util.concurrent.ConcurrentHashMap;

/**
 * After fix #11 outbound races watch inbound (#6b), pause phone-initiated RFCOMM so the watch
 * can dial {@code 5e8945b0} (fix #8 connected=true window).
 */
public final class WearRfcommOutboundDefer {
    private static final long INBOUND_PRIORITY_MS = 90_000L;
    private static final long BROKEN_PIPE_COOLDOWN_MS = 45_000L;

    private static final ConcurrentHashMap<String, Long> deferUntilMs = new ConcurrentHashMap<>();

    private WearRfcommOutboundDefer() {}

    public static void noteWatchInboundAccept(String address) {
        if (address == null) return;
        long until = System.currentTimeMillis() + INBOUND_PRIORITY_MS;
        deferUntilMs.put(address, until);
        WearDiagnostics.info("fix12_inbound_priority address=" + address + " ms=" + INBOUND_PRIORITY_MS);
    }

    public static void noteOutboundBrokenPipe(String address) {
        if (address == null) return;
        long until = System.currentTimeMillis() + BROKEN_PIPE_COOLDOWN_MS;
        deferUntilMs.merge(address, until, Math::max);
        WearDiagnostics.info("fix12_await_watch_inbound address=" + address + " ms="
                + BROKEN_PIPE_COOLDOWN_MS + " reason=broken_pipe");
    }

    public static boolean shouldDeferOutbound(String address) {
        if (address == null) return false;
        Long until = deferUntilMs.get(address);
        if (until == null) return false;
        if (System.currentTimeMillis() < until) {
            return true;
        }
        deferUntilMs.remove(address);
        return false;
    }

    public static void clearAll() {
        deferUntilMs.clear();
        WearDiagnostics.info("fix12_outbound_defer_cleared all");
    }
}