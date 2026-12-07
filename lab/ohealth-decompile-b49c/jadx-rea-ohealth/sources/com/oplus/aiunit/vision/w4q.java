package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothGatt;
import java.util.UUID;

/* loaded from: classes7.dex */
public class w4q extends naq {
    public final /* synthetic */ t3q a;

    public w4q(t3q t3qVar) {
        this.a = t3qVar;
    }

    @Override // com.oplus.aiunit.vision.naq
    public void a(BluetoothGatt bluetoothGatt, int i, int i2) {
        t3q t3qVar = this.a;
        t3qVar.m(t3qVar.j(t3qVar.r, "A5OtaPlugin.onMtuChanged:" + i + "; staus=" + i2, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        this.a.p(i - 3);
    }

    @Override // com.oplus.aiunit.vision.naq
    public void f(UUID uuid, UUID uuid2, byte[] bArr) {
        if (uuid == null || uuid2 == null || bArr == null) {
            return;
        }
        if (this.a.x) {
            t3q t3qVar = this.a;
            t3qVar.m(t3qVar.j(t3qVar.r, "onCharacteristicChange.Task canceled", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        } else if (uuid.equals(p9q.I)) {
            this.a.w(uuid, uuid2, bArr);
        }
    }

    @Override // com.oplus.aiunit.vision.naq
    public void g(UUID uuid, UUID uuid2, byte[] bArr, com.lifesense.plugin.ble.a.a.u uVar) {
        if (uuid == null || uuid2 == null) {
            return;
        }
        if (this.a.x) {
            t3q t3qVar = this.a;
            t3qVar.m(t3qVar.j(t3qVar.r, "onCharacteristicWrite.Task canceled", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        } else if (uuid.equals(p9q.I)) {
            this.a.z(bArr, uuid2);
        }
    }
}
