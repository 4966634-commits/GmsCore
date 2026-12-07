package com.heytap.accessory.pair.seeker.device;

import android.bluetooth.BluetoothDevice;
import androidx.annotation.NonNull;

/* loaded from: classes8.dex */
public class DeviceFactory {
    private static final String TAG = "DeviceFactory";

    public static BaseDevice createDevice(@NonNull BluetoothDevice bluetoothDevice) {
        return new ModelIdDevice(bluetoothDevice);
    }

    public static BaseDevice createDevice(@NonNull BluetoothDevice bluetoothDevice, @NonNull int i) {
        return new ModelIdDevice(bluetoothDevice, i);
    }
}
