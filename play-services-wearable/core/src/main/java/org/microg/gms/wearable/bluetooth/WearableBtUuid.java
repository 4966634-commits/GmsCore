/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;

import java.util.UUID;

/** Standard Wear OS Bluetooth RFCOMM service UUID (WearableBt). */
public final class WearableBtUuid {
    public static final UUID SERVICE =
            UUID.fromString("5e8945b0-9525-11e3-a5e2-0800200c9a66");
    public static final ParcelUuid PARCEL = ParcelUuid.fromString(SERVICE.toString());

    private WearableBtUuid() {}

    /**
     * Returns true when the device lists the WearableBt UUID, or UUIDs are not cached yet
     * (common right after bonding before SDP completes).
     */
    public static boolean isLikelyWearDevice(BluetoothDevice device) {
        if (device == null) return false;
        ParcelUuid[] uuids = device.getUuids();
        if (uuids == null || uuids.length == 0) return true;
        for (ParcelUuid uuid : uuids) {
            if (PARCEL.equals(uuid)) return true;
        }
        return false;
    }
}