package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothDevice;
import com.lifesense.plugin.ble.data.LSDeviceInfo;

/* loaded from: classes7.dex */
public class flc {
    public BluetoothDevice a;
    public LSDeviceInfo b;

    public synchronized BluetoothDevice a() {
        return this.a;
    }

    public synchronized LSDeviceInfo b() {
        return this.b;
    }

    public synchronized void c(BluetoothDevice bluetoothDevice) {
        this.a = bluetoothDevice;
    }

    public synchronized void d(LSDeviceInfo lSDeviceInfo) {
        this.b = lSDeviceInfo;
    }
}
