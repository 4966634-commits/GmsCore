/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import android.bluetooth.BluetoothDevice;

import java.util.Locale;
import java.util.UUID;

/** OPW3 bonded SDP UUIDs (HeyTap Accessory), from hardware export 2026-12-07. */
public final class WearOpw3HeytapUuids {
    public static final UUID A49EBB15 =
            UUID.fromString("a49ebb15-cb06-495c-9f4f-bb80a90cdf00");
    public static final UUID A49EAA15 =
            UUID.fromString("a49eaa15-cb06-495c-9f4f-bb80a90cdf00");
    public static final UUID U3675C0FF =
            UUID.fromString("3675c0ff-21a6-4f96-9984-09d4f10c64f9");
    public static final UUID U1C81447B =
            UUID.fromString("1c81447b-f48d-4d17-a606-3ff36527045a");
    public static final UUID UDF21FE2C =
            UUID.fromString("df21fe2c-2515-4fdb-8886-f12c4d67927c");

    public static final UUID[] PROBE_ORDER = {
            A49EBB15, A49EAA15, U3675C0FF, U1C81447B, UDF21FE2C,
    };

    private WearOpw3HeytapUuids() {}

    public static boolean looksLikeOpw3(BluetoothDevice device) {
        if (device == null) return false;
        String name = device.getName();
        if (name == null) return false;
        return name.toLowerCase(Locale.ROOT).contains("oneplus watch");
    }

    /** Bonded OPW3 / HeyTap-SDP watch eligible for read-only RFCOMM probe. */
    public static boolean shouldRunHeytapProbe(BluetoothDevice device) {
        if (device == null) return false;
        if (looksLikeOpw3(device)) return true;
        android.os.ParcelUuid[] uuids = device.getUuids();
        if (uuids == null) return false;
        for (android.os.ParcelUuid parcel : uuids) {
            if (parcel == null) continue;
            UUID u = parcel.getUuid();
            if (u == null) continue;
            for (UUID known : PROBE_ORDER) {
                if (known.equals(u)) return true;
            }
        }
        return false;
    }
}