/*
 * SPDX-FileCopyrightText: 2026 StuffNet (local/health-bridge, ac5c8501); microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;

import org.microg.gms.wearable.diag.WearDiagnostics;

import java.io.IOException;
import java.util.UUID;

/**
 * Opens an RFCOMM socket: insecure SDP, secure SDP, then reflective channel scan (1–8).
 * Ported from fork branch {@code local/health-bridge}; caller runs
 * {@link BluetoothSocket#connect()} (e.g. with a timeout wrapper).
 */
public final class WearBluetoothRfcomm {

    private WearBluetoothRfcomm() {}

    public static BluetoothSocket open(BluetoothDevice device, UUID serviceUuid) throws IOException {
        String address = device != null ? device.getAddress() : "?";
        IOException last = null;
        try {
            WearDiagnostics.info("rfcomm_open_try method=insecure address=" + address);
            return device.createInsecureRfcommSocketToServiceRecord(serviceUuid);
        } catch (IOException e) {
            last = e;
            WearDiagnostics.info("rfcomm_open_failed method=insecure address=" + address
                    + " err=" + e.getMessage());
        }
        try {
            WearDiagnostics.info("rfcomm_open_try method=secure_sdp address=" + address);
            return device.createRfcommSocketToServiceRecord(serviceUuid);
        } catch (IOException e) {
            last = e;
            WearDiagnostics.info("rfcomm_open_failed method=secure_sdp address=" + address
                    + " err=" + e.getMessage());
        }
        for (int channel = 1; channel <= 8; channel++) {
            try {
                BluetoothSocket socket = fallbackSocket(device, channel);
                if (socket != null) {
                    WearDiagnostics.info("rfcomm_open_ok method=channel_fallback address="
                            + address + " channel=" + channel);
                    return socket;
                }
            } catch (IOException e) {
                last = e;
            }
        }
        WearDiagnostics.info("rfcomm_open_failed method=all address=" + address);
        if (last != null) {
            throw last;
        }
        throw new IOException("no RFCOMM open method succeeded");
    }

    private static BluetoothSocket fallbackSocket(BluetoothDevice device, int channel) throws IOException {
        try {
            return (BluetoothSocket) device.getClass()
                    .getMethod("createRfcommSocket", int.class)
                    .invoke(device, channel);
        } catch (ReflectiveOperationException e) {
            throw new IOException("reflective createRfcommSocket", e);
        }
    }
}