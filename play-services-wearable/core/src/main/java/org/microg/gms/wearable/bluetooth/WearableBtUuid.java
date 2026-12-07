/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;

import java.util.Locale;
import java.util.UUID;

/** Standard Wear OS Bluetooth RFCOMM service UUID (WearableBt). */
public final class WearableBtUuid {
    public static final UUID SERVICE =
            UUID.fromString("5e8945b0-9525-11e3-a5e2-0800200c9a66");
    public static final ParcelUuid PARCEL = ParcelUuid.fromString(SERVICE.toString());
    private static final UUID NULL_UUID = new UUID(0L, 0L);

    private static final String[] WEAR_NAME_MARKERS = {
            "oneplus watch",
            "pixel watch",
            "ticwatch",
            "galaxy watch",
            "oppo watch",
            "realme watch",
    };

    private WearableBtUuid() {}

    /** True when {@link BluetoothDevice#getUuids()} is missing or only placeholder/null UUIDs. */
    public static boolean isUuidCacheEmpty(ParcelUuid[] uuids) {
        if (uuids == null || uuids.length == 0) return true;
        for (ParcelUuid parcel : uuids) {
            if (parcel == null) continue;
            UUID u = parcel.getUuid();
            if (u != null && !NULL_UUID.equals(u)) return false;
        }
        return true;
    }

    public static boolean hasWearServiceUuid(BluetoothDevice device) {
        if (device == null) return false;
        ParcelUuid[] uuids = device.getUuids();
        if (uuids == null) return false;
        for (ParcelUuid uuid : uuids) {
            if (PARCEL.equals(uuid)) return true;
        }
        return false;
    }

    public static boolean looksLikeWearByNameOrClass(BluetoothDevice device) {
        if (device == null) return false;
        String name = device.getName();
        if (name != null) {
            String lower = name.toLowerCase(Locale.ROOT);
            for (String marker : WEAR_NAME_MARKERS) {
                if (lower.contains(marker)) return true;
            }
        }
        try {
            BluetoothClass btClass = device.getBluetoothClass();
            if (btClass != null
                    && btClass.getMajorDeviceClass() == BluetoothClass.Device.Major.WEARABLE) {
                return true;
            }
        } catch (Exception ignored) {
        }
        return false;
    }

    /**
     * Whether outbound secure RFCOMM to WearableBt should be attempted for this bonded device.
     */
    public static boolean shouldAttemptWearRfcomm(BluetoothDevice device) {
        if (device == null) return false;
        if (hasWearServiceUuid(device)) return true;
        return looksLikeWearByNameOrClass(device);
    }

    /**
     * @deprecated Use {@link #shouldAttemptWearRfcomm} for connection decisions.
     */
    @Deprecated
    public static boolean isLikelyWearDevice(BluetoothDevice device) {
        return shouldAttemptWearRfcomm(device);
    }
}