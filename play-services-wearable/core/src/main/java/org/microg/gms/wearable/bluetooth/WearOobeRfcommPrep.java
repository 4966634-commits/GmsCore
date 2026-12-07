/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import androidx.annotation.RequiresPermission;

import org.microg.gms.wearable.diag.WearDiagnostics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** OOBE: SDP refresh, bond-aware HeyTap probe, outbound prep from {@code putConfig} address. */
public final class WearOobeRfcommPrep {
    private static final ExecutorService EXEC = Executors.newSingleThreadExecutor();

    private WearOobeRfcommPrep() {}

    public static void schedule(Context context, String watchAddress, String reason) {
        if (context == null || watchAddress == null || watchAddress.isEmpty()) return;
        EXEC.execute(() -> run(context.getApplicationContext(), watchAddress, reason));
    }

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    private static void run(Context app, String watchAddress, String reason) {
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        if (adapter == null) return;
        BluetoothDevice device;
        try {
            device = adapter.getRemoteDevice(watchAddress);
        } catch (IllegalArgumentException e) {
            WearDiagnostics.info("oobe_rfcomm_prep_bad_address address=" + watchAddress
                    + " reason=" + reason);
            return;
        }
        int bond = device.getBondState();
        String name = device.getName();
        WearDiagnostics.info("oobe_rfcomm_prep reason=" + reason + " address=" + watchAddress
                + " bond_state=" + bond + " name=" + name);
        if (bond != BluetoothDevice.BOND_BONDED) {
            WearDiagnostics.info("oobe_rfcomm_prep_wait_bond address=" + watchAddress
                    + " hint=probe_and_wear_outbound_after_BOND_BONDED");
            return;
        }
        try {
            device.fetchUuidsWithSdp();
        } catch (Exception e) {
            WearDiagnostics.info("oobe_rfcomm_prep_sdp_failed address=" + watchAddress + " err="
                    + e.getMessage());
        }
        WearDiagnostics.info("oobe_rfcomm_prep sdp wear_uuid_advertised="
                + WearableBtUuid.hasWearServiceUuid(device));
        if (!WearableBtUuid.hasWearServiceUuid(device)) {
            WearHeytapRfcommProbe.runOnceIfNeeded(device);
        }
    }
}