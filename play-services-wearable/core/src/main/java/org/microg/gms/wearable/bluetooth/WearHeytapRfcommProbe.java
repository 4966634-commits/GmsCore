/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;

import org.microg.gms.wearable.diag.WearHandshakeDiagnostics;
import org.microg.gms.wearable.diag.WearDiagnostics;

import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Read-only RFCOMM probes on OPW3 HeyTap SDP UUIDs (not Google Wear framing).
 * OHealth uses {@code com.heytap.accessory} on these channels; GMS WearableBt stays on
 * {@link WearableBtUuid#SERVICE}.
 */
public final class WearHeytapRfcommProbe {
    private static final ConcurrentHashMap<String, Boolean> PROBED_BY_ADDRESS =
            new ConcurrentHashMap<>();
    private static final int READ_MS = 400;
    private static final int MAX_BYTES = 48;

    private WearHeytapRfcommProbe() {}

    public static void runOnceIfNeeded(BluetoothDevice device) {
        if (device == null || !WearOpw3HeytapUuids.shouldRunHeytapProbe(device)) return;
        if (WearableBtUuid.hasWearServiceUuid(device)) return;
        String address = device.getAddress();
        int bond = device.getBondState();
        if (bond != BluetoothDevice.BOND_BONDED) {
            WearDiagnostics.info("heytap_rfcomm_probe_skip address=" + address
                    + " bond_state=" + bond);
            return;
        }
        if (PROBED_BY_ADDRESS.putIfAbsent(address, Boolean.TRUE) != null) return;
        WearDiagnostics.info("heytap_rfcomm_probe_begin address=" + address
                + " wear_uuid_advertised=false");
        for (UUID uuid : WearOpw3HeytapUuids.PROBE_ORDER) {
            probeOne(device, uuid);
        }
        WearDiagnostics.info("heytap_rfcomm_probe_end address=" + address);
    }

    private static void probeOne(BluetoothDevice device, UUID uuid) {
        String address = device.getAddress();
        BluetoothSocket socket = null;
        try {
            WearDiagnostics.info("heytap_rfcomm_probe_try address=" + address + " uuid=" + uuid);
            socket = device.createRfcommSocketToServiceRecord(uuid);
            socket.connect();
            WearDiagnostics.info("heytap_rfcomm_probe_connected address=" + address
                    + " uuid=" + uuid);
            InputStream in = socket.getInputStream();
            long deadline = System.currentTimeMillis() + READ_MS;
            byte[] buf = new byte[MAX_BYTES];
            int total = 0;
            while (System.currentTimeMillis() < deadline && total < MAX_BYTES) {
                int avail = in.available();
                if (avail > 0) {
                    int n = in.read(buf, total, Math.min(avail, MAX_BYTES - total));
                    if (n < 0) break;
                    total += n;
                } else {
                    Thread.sleep(25);
                }
            }
            if (total == 0) {
                WearDiagnostics.info("heytap_rfcomm_probe_read address=" + address + " uuid="
                        + uuid + " bytes=0 (watch sent nothing in " + READ_MS + "ms)");
            } else {
                WearDiagnostics.info("heytap_rfcomm_probe_read address=" + address + " uuid="
                        + uuid + " bytes=" + total + " hex="
                        + WearHandshakeDiagnostics.bytesToHex(buf, total));
            }
        } catch (IOException | InterruptedException e) {
            String err = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
            WearDiagnostics.info("heytap_rfcomm_probe_failed address=" + address + " uuid=" + uuid
                    + " err=" + err);
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
        } finally {
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException ignored) {
                }
            }
        }
    }
}