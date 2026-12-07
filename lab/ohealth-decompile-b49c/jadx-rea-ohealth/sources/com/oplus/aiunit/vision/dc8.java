package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;

/* loaded from: classes12.dex */
public class dc8 extends xb8 {
    public final BluetoothGattCharacteristic a;
    public final byte[] b;
    public final wo2<Void> c;

    public dc8(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, wo2<Void> wo2Var) {
        this.a = bluetoothGattCharacteristic;
        this.b = bArr;
        this.c = wo2Var;
    }

    @Override // com.oplus.aiunit.vision.xb8
    public void a(BluetoothGatt bluetoothGatt) {
        r6p.a("GattCommandWrite", "Writing " + this.b.length + " bytes ," + im8.a(this.b) + " to " + this.a.getUuid());
        this.a.setValue(this.b);
        if (bluetoothGatt.writeCharacteristic(this.a)) {
            return;
        }
        r6p.b("GattCommandWrite", "Failed to initiate write characteristic");
    }

    @Override // com.oplus.aiunit.vision.xb8
    public void c(Throwable th) {
        r6p.k("GattCommandWrite", "onWrite onError : " + th);
        wo2<Void> wo2Var = this.c;
        if (wo2Var != null) {
            wo2Var.a(th, 205);
        }
    }

    @Override // com.oplus.aiunit.vision.xb8
    public void f() {
        wo2<Void> wo2Var = this.c;
        if (wo2Var != null) {
            wo2Var.onSuccess(null);
        }
    }
}
