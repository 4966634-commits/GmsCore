/*
 * SPDX-FileCopyrightText: 2026 StuffNet (Cursor agent) — microG/GmsCore#2843
 * SPDX-License-Identifier: Apache-2.0
 */
package org.microg.gms.wearable.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.util.Log;

import java.io.IOException;
import java.util.UUID;

/**
 * Opens an RFCOMM socket (insecure SDP, secure SDP, reflective channel scan).
 * Caller runs {@link BluetoothSocket#connect()} (e.g. with a timeout wrapper).
 */
public final class WearBluetoothRfcomm {
    private static final String TAG = "GmsWearBtRfcomm";

    private WearBluetoothRfcomm() {
    }

    public static BluetoothSocket open(BluetoothDevice device, UUID serviceUuid) throws IOException {
        IOException last = null;
        try {
            return device.createInsecureRfcommSocketToServiceRecord(serviceUuid);
        } catch (IOException e) {
            last = e;
            Log.d(TAG, "insecure RFCOMM open failed for " + device.getAddress() + ": " + e.getMessage());
        }
        try {
            return device.createRfcommSocketToServiceRecord(serviceUuid);
        } catch (IOException e) {
            last = e;
            Log.d(TAG, "secure RFCOMM open failed for " + device.getAddress() + ": " + e.getMessage());
        }
        for (int channel = 1; channel <= 8; channel++) {
            try {
                BluetoothSocket socket = fallbackSocket(device, channel);
                if (socket != null) {
                    Log.d(TAG, "using fallback channel " + channel + " for " + device.getAddress());
                    return socket;
                }
            } catch (IOException e) {
                last = e;
            }
        }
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