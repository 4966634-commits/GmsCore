/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import android.text.TextUtils;

import com.google.android.gms.wearable.ConnectionConfiguration;

import org.microg.gms.wearable.WearableImpl;
import org.microg.gms.wearable.diag.WearDiagnostics;

/**
 * Stock GMS / OP7 OOBE: first BT client RFCOMM attempt often fails with channel already opened
 * (WearProxy server accepts watch first); retry ~1s succeeds.
 */
public final class WearRfcommClientRaceRetry {
    public static final long RETRY_DELAY_MS = 1_100L;

    private WearRfcommClientRaceRetry() {}

    public static boolean isOobeClientConfig(ConnectionConfiguration config) {
        if (config == null || config.role != WearableImpl.ROLE_CLIENT) return false;
        if (config.type != WearableImpl.TYPE_BLUETOOTH_RFCOMM && config.type != 5) return false;
        return TextUtils.isEmpty(config.peerNodeId) && TextUtils.isEmpty(config.nodeId);
    }

    public static boolean isRaceError(String message) {
        if (message == null) return false;
        String m = message.toLowerCase(java.util.Locale.ROOT);
        if (m.contains("already opened")) return true;
        if (m.contains("broken pipe")) return true;
        if (m.contains("read failed") && m.contains("read ret: -1")) return true;
        if (m.contains("socket closed")) return true;
        return false;
    }

    public static boolean shouldFastRetry(ConnectionConfiguration config, String errorMessage) {
        if (!isOobeClientConfig(config) || !isRaceError(errorMessage)) return false;
        WearDiagnostics.info("rfcomm_outbound_retry_race address=" + config.address
                + " delay_ms=" + RETRY_DELAY_MS + " reason=" + errorMessage);
        return true;
    }
}