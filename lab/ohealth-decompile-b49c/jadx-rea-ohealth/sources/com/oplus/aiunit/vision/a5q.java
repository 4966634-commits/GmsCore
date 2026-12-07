package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCallback;
import android.text.TextUtils;
import com.lifesense.plugin.ble.data.LSDeviceInfo;

/* loaded from: classes7.dex */
public class a5q {
    public String a;
    public BluetoothDevice b;
    public BluetoothGattCallback c;
    public LSDeviceInfo d;
    public int e;

    public a5q(String str, BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback) {
        this.b = bluetoothDevice;
        this.c = bluetoothGattCallback;
        this.a = str;
    }

    public void a(LSDeviceInfo lSDeviceInfo) {
        this.d = lSDeviceInfo;
    }

    public boolean b() {
        BluetoothDevice bluetoothDevice = this.b;
        return bluetoothDevice == null || TextUtils.isEmpty(bluetoothDevice.getAddress()) || this.c == null;
    }

    public synchronized BluetoothDevice c() {
        return this.b;
    }

    public synchronized BluetoothGattCallback d() {
        return this.c;
    }

    public synchronized String e() {
        return this.a;
    }

    public String toString() {
        return "IBGattConnect [macAddress=" + this.a + ", device=" + this.b + ", gattCallback=" + this.c + ", mDevice=" + this.d + ", connectCount=" + this.e + "]";
    }
}
