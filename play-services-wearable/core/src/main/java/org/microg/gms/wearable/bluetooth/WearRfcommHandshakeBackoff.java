/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import org.microg.gms.wearable.diag.WearDiagnostics;

import java.util.concurrent.ConcurrentHashMap;

/** Per-address backoff after repeated Bluetooth Connect handshake failures. */
public final class WearRfcommHandshakeBackoff {
    private static final int MAX_FAILURES = 5;
    private static final long BACKOFF_MS = 120_000L;

    private static final ConcurrentHashMap<String, Integer> failureCounts = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Long> backoffUntilMs = new ConcurrentHashMap<>();

    private WearRfcommHandshakeBackoff() {}

    public static boolean isInBackoff(String address) {
        if (address == null) return false;
        Long until = backoffUntilMs.get(address);
        if (until == null) return false;
        if (System.currentTimeMillis() < until) {
            return true;
        }
        backoffUntilMs.remove(address);
        failureCounts.remove(address);
        return false;
    }

    public static void recordHandshakeFailure(String address) {
        if (address == null) return;
        int count = failureCounts.merge(address, 1, Integer::sum);
        WearDiagnostics.info("handshake_failure_count address=" + address + " count=" + count);
        if (count >= MAX_FAILURES) {
            long until = System.currentTimeMillis() + BACKOFF_MS;
            backoffUntilMs.put(address, until);
            WearDiagnostics.info("handshake_backoff_start address=" + address + " ms=" + BACKOFF_MS);
        }
    }

    public static void reset(String address) {
        if (address == null) return;
        failureCounts.remove(address);
        backoffUntilMs.remove(address);
    }

    /** Clears all handshake backoff state (debug Retry connect). */
    public static void clearAll() {
        failureCounts.clear();
        backoffUntilMs.clear();
        WearDiagnostics.info("handshake_backoff_cleared all");
    }
}