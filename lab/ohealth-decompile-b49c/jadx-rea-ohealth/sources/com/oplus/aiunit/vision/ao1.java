package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothDevice;
import java.util.Arrays;

/* loaded from: classes7.dex */
public class ao1 {
    public BluetoothDevice a;
    public String b;
    public String c;
    public byte[] d;
    public int e;

    public String a() {
        return this.c;
    }

    public BluetoothDevice b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public int d() {
        return this.e;
    }

    public byte[] e() {
        return this.d;
    }

    public void f(String str) {
        this.c = str;
    }

    public void g(BluetoothDevice bluetoothDevice) {
        this.a = bluetoothDevice;
    }

    public void h(String str) {
        this.b = str;
    }

    public void i(int i) {
        this.e = i;
    }

    public void j(byte[] bArr) {
        this.d = bArr;
    }

    public String toString() {
        return "BleScanResults [device=" + this.a + ", name=" + this.b + ", address=" + this.c + ", scanRecord=" + Arrays.toString(this.d) + ", rssi=" + this.e + "]";
    }
}
