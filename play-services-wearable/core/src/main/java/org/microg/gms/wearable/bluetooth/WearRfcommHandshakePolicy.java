/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import android.bluetooth.BluetoothDevice;

/**
 * Stock GMS on bonded OPW3: BT auth/encryption only; Wear {@code Connect} protobuf on the wire.
 * No application-level UKEY2 selector ({@code 0x08}) before Connect.
 */
public final class WearRfcommHandshakePolicy {
    private static final int PEEK_MS_BONDED = 500;
    private static final int PEEK_MS_DEFAULT = 100;

    private WearRfcommHandshakePolicy() {}

    public static boolean isBonded(BluetoothDevice device) {
        return device != null && device.getBondState() == BluetoothDevice.BOND_BONDED;
    }

    /** Bonded watch RFCOMM → plaintext Wear Connect handshake only. */
    public static boolean usePlaintextWearConnectOnly(BluetoothDevice device, String rfcommOpenMethod) {
        if (isBonded(device)) {
            return true;
        }
        return WearUkey2BeforeConnect.shouldSkipForRfcommMethod(rfcommOpenMethod);
    }

    public static int peekMsBeforeConnect(BluetoothDevice device, String rfcommOpenMethod) {
        if (usePlaintextWearConnectOnly(device, rfcommOpenMethod)) {
            return PEEK_MS_BONDED;
        }
        if (rfcommOpenMethod != null && rfcommOpenMethod.contains("secure")) {
            return 300;
        }
        return PEEK_MS_DEFAULT;
    }
}