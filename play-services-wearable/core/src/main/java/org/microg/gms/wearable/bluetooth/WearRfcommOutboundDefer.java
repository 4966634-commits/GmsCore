/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import org.microg.gms.wearable.diag.WearDiagnostics;

import java.util.concurrent.ConcurrentHashMap;

/**
 * Fix #13: pause phone-initiated RFCOMM after watch inbound accept or outbound Broken pipe.
 */
public final class WearRfcommOutboundDefer {
    private static final long INBOUND_PRIORITY_MS = 90_000L;
    private static final long BROKEN_PIPE_COOLDOWN_MS = 45_000L;

    private static final ConcurrentHashMap<String, Long> deferUntilMs = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Long> inboundAcceptMs = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Long> accountMatchBypassUntilMs =
            new ConcurrentHashMap<>();

    private static final long ACCOUNT_MATCH_BYPASS_MS = 120_000L;

    private WearRfcommOutboundDefer() {}

    public static void noteAccountMatchControlPlane(String address) {
        if (address == null) return;
        accountMatchBypassUntilMs.put(normalize(address),
                System.currentTimeMillis() + ACCOUNT_MATCH_BYPASS_MS);
        clearDeferForControlPlane(address);
        WearDiagnostics.info("fix13_account_match_outbound_bypass address=" + address);
    }

    public static void clearAccountMatchControlPlane(String address) {
        if (address == null) return;
        accountMatchBypassUntilMs.remove(normalize(address));
    }

    public static void clearDeferForControlPlane(String address) {
        if (address == null) return;
        deferUntilMs.remove(normalize(address));
    }

    public static boolean isAccountMatchBypassActive(String address) {
        if (address == null) return false;
        Long bypass = accountMatchBypassUntilMs.get(normalize(address));
        if (bypass == null) return false;
        if (System.currentTimeMillis() < bypass) {
            return true;
        }
        accountMatchBypassUntilMs.remove(normalize(address));
        return false;
    }

    public static void noteWatchInboundAccept(String address) {
        if (address == null) return;
        long now = System.currentTimeMillis();
        inboundAcceptMs.put(normalize(address), now);
        long until = now + INBOUND_PRIORITY_MS;
        deferUntilMs.put(normalize(address), until);
        WearDiagnostics.info("fix13_inbound_priority address=" + address + " ms="
                + INBOUND_PRIORITY_MS);
    }

    public static void noteOutboundBrokenPipe(String address) {
        if (address == null) return;
        long until = System.currentTimeMillis() + BROKEN_PIPE_COOLDOWN_MS;
        deferUntilMs.merge(normalize(address), until, Math::max);
        WearDiagnostics.info("fix13_await_watch_inbound address=" + address + " ms="
                + BROKEN_PIPE_COOLDOWN_MS + " reason=broken_pipe");
    }

    public static boolean hasInboundAcceptForWatch(String address) {
        if (address == null) return false;
        return inboundAcceptMs.containsKey(normalize(address));
    }

    public static boolean shouldDeferOutbound(String address) {
        if (address == null) return false;
        Long bypass = accountMatchBypassUntilMs.get(normalize(address));
        if (bypass != null) {
            if (System.currentTimeMillis() < bypass) {
                return false;
            }
            accountMatchBypassUntilMs.remove(normalize(address));
        }
        Long until = deferUntilMs.get(normalize(address));
        if (until == null) return false;
        if (System.currentTimeMillis() < until) {
            return true;
        }
        deferUntilMs.remove(normalize(address));
        return false;
    }

    private static String normalize(String address) {
        return address.toUpperCase(java.util.Locale.US);
    }
}