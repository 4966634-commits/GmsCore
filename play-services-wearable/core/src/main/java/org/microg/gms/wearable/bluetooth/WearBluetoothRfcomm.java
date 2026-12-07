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
 * Opens an RFCOMM socket: by default <strong>secure SDP first</strong> (Wear OS expects this on
 * bonded watches), then insecure SDP, then reflective channels 1–8.
 */
public final class WearBluetoothRfcomm {

    private WearBluetoothRfcomm() {}

    public static final class OpenResult {
        public final BluetoothSocket socket;
        /** secure_sdp, insecure_sdp, or channel_fallback_N */
        public final String method;

        OpenResult(BluetoothSocket socket, String method) {
            this.socket = socket;
            this.method = method;
        }
    }

    public static OpenResult open(BluetoothDevice device, UUID serviceUuid) throws IOException {
        return open(device, serviceUuid, true);
    }

    public static OpenResult open(BluetoothDevice device, UUID serviceUuid, boolean secureFirst)
            throws IOException {
        String address = device != null ? device.getAddress() : "?";
        IOException last = null;

        if (secureFirst) {
            try {
                WearDiagnostics.info("rfcomm_open_try method=secure_sdp address=" + address);
                BluetoothSocket s = device.createRfcommSocketToServiceRecord(serviceUuid);
                WearDiagnostics.info("rfcomm_open_ok method=secure_sdp address=" + address
                        + " uuid=" + serviceUuid);
                return new OpenResult(s, "secure_sdp");
            } catch (IOException e) {
                last = e;
                WearDiagnostics.info("rfcomm_open_failed method=secure_sdp address=" + address
                        + " err=" + e.getMessage());
            }
            try {
                WearDiagnostics.info("rfcomm_open_try method=insecure address=" + address
                        + " uuid=" + serviceUuid);
                BluetoothSocket s = device.createInsecureRfcommSocketToServiceRecord(serviceUuid);
                WearDiagnostics.info("rfcomm_open_ok method=insecure_sdp address=" + address
                        + " uuid=" + serviceUuid);
                return new OpenResult(s, "insecure_sdp");
            } catch (IOException e) {
                last = e;
                WearDiagnostics.info("rfcomm_open_failed method=insecure address=" + address
                        + " err=" + e.getMessage());
            }
        } else {
            try {
                WearDiagnostics.info("rfcomm_open_try method=insecure address=" + address
                        + " uuid=" + serviceUuid);
                BluetoothSocket s = device.createInsecureRfcommSocketToServiceRecord(serviceUuid);
                WearDiagnostics.info("rfcomm_open_ok method=insecure_sdp address=" + address);
                return new OpenResult(s, "insecure_sdp");
            } catch (IOException e) {
                last = e;
                WearDiagnostics.info("rfcomm_open_failed method=insecure address=" + address
                        + " err=" + e.getMessage());
            }
            try {
                WearDiagnostics.info("rfcomm_open_try method=secure_sdp address=" + address);
                return new OpenResult(device.createRfcommSocketToServiceRecord(serviceUuid), "secure_sdp");
            } catch (IOException e) {
                last = e;
                WearDiagnostics.info("rfcomm_open_failed method=secure_sdp address=" + address
                        + " err=" + e.getMessage());
            }
        }

        for (int channel = 1; channel <= 8; channel++) {
            try {
                BluetoothSocket socket = fallbackSocket(device, channel);
                if (socket != null) {
                    String method = "channel_fallback_" + channel;
                    WearDiagnostics.info("rfcomm_open_ok method=" + method + " address=" + address);
                    return new OpenResult(socket, method);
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