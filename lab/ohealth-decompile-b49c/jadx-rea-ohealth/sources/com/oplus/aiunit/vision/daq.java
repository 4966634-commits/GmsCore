package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.UUID;

@SuppressLint({"NewApi"})
/* loaded from: classes7.dex */
public class daq {
    public int a;
    public int b;
    public int c;
    public BluetoothGatt d;
    public String e;
    public BluetoothGattCharacteristic f;
    public BluetoothGattDescriptor g;
    public com.lifesense.plugin.ble.a.a.o h;
    public kbq i;
    public int j;
    public boolean k = true;
    public String l;

    public daq(BluetoothGatt bluetoothGatt) {
        this.d = bluetoothGatt;
        if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
            return;
        }
        this.e = bluetoothGatt.getDevice().getAddress();
    }

    public BluetoothGatt a() {
        return this.d;
    }

    public void b(int i) {
        this.j = i;
    }

    public void c(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        this.f = bluetoothGattCharacteristic;
    }

    public void d(com.lifesense.plugin.ble.a.a.o oVar) {
        this.h = oVar;
    }

    public void e(String str) {
        this.l = str;
    }

    public void f(boolean z) {
        this.k = z;
    }

    public BluetoothGattCharacteristic g() {
        return this.f;
    }

    public com.lifesense.plugin.ble.a.a.o h() {
        return this.h;
    }

    public kbq i() {
        return this.i;
    }

    public String j() {
        return this.l;
    }

    public boolean k() {
        return this.k;
    }

    public String l() {
        return "IBGattMessage [gatt=" + d5q.d(this.d) + ", service=" + d5q.k(n()) + ", characteristic=" + d5q.k(m()) + ", action=" + this.h + ", mtuValue=" + this.j + ", dataPacket=" + this.i + "]";
    }

    public UUID m() {
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f;
        if (bluetoothGattCharacteristic == null) {
            return null;
        }
        return bluetoothGattCharacteristic.getUuid();
    }

    public UUID n() {
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f;
        if (bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getService() == null) {
            return null;
        }
        return this.f.getService().getUuid();
    }

    public int o() {
        return this.j;
    }

    public String toString() {
        return "IBGattMessage [status=" + this.a + ", newState=" + this.b + ", rssi=" + this.c + ", gatt=" + this.d + ", macAddress=" + this.e + ", service=" + d5q.k(n()) + ", characteristic=" + d5q.k(m()) + ", descriptor=" + this.g + ", action=" + this.h + ", dataPacket=" + this.i + "]";
    }

    public daq(BluetoothGatt bluetoothGatt, kbq kbqVar) {
        this.d = bluetoothGatt;
        this.i = kbqVar;
        if (bluetoothGatt != null && bluetoothGatt.getDevice() != null) {
            this.e = bluetoothGatt.getDevice().getAddress();
        }
        if (kbqVar == null || bluetoothGatt == null) {
            return;
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristicB = zaq.b(bluetoothGatt.getServices(), kbqVar.j());
        this.f = bluetoothGattCharacteristicB;
        if (bluetoothGattCharacteristicB != null) {
            this.f.setWriteType(1 != kbqVar.f() ? 2 : 1);
        }
    }
}
