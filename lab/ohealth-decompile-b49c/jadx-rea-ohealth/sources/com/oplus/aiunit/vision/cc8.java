package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Handler;
import android.os.Looper;
import java.util.UUID;

/* loaded from: classes12.dex */
public class cc8 extends xb8 {
    public static final UUID f = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    public final BluetoothGattCharacteristic a;
    public final boolean b;
    public final wo2<Void> c;
    public final Handler d;
    public final boolean e;

    public class a implements Runnable {
        public final /* synthetic */ BluetoothGatt i;

        public a(BluetoothGatt bluetoothGatt) {
            this.i = bluetoothGatt;
        }

        @Override // java.lang.Runnable
        public void run() {
            BluetoothGattDescriptor descriptor = cc8.this.a.getDescriptor(cc8.f);
            if (descriptor == null) {
                cc8.this.c(new RuntimeException("Failed to set notification. Didn't find GATT descriptor!"));
                return;
            }
            if (cc8.this.e) {
                descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
            } else {
                descriptor.setValue(BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
            }
            if (this.i.writeDescriptor(descriptor)) {
                return;
            }
            r6p.b("GattSetNotificationCommand", "Failed to write to descriptor");
        }
    }

    public cc8(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z, boolean z2, wo2<Void> wo2Var) {
        this.a = bluetoothGattCharacteristic;
        this.b = z;
        this.e = z2;
        this.c = wo2Var;
        if (Looper.myLooper() == null) {
            this.d = new Handler(Looper.getMainLooper());
        } else {
            this.d = new Handler();
        }
    }

    @Override // com.oplus.aiunit.vision.xb8
    public void a(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt.setCharacteristicNotification(this.a, this.b)) {
            this.d.postDelayed(new a(bluetoothGatt), 1000L);
        } else {
            c(new RuntimeException("Failed to initiate set characteristic notification"));
        }
    }

    @Override // com.oplus.aiunit.vision.xb8
    public void b() {
        wo2<Void> wo2Var = this.c;
        if (wo2Var != null) {
            wo2Var.onSuccess(null);
        }
    }

    @Override // com.oplus.aiunit.vision.xb8
    public void c(Throwable th) {
        r6p.a("GattSetNotificationCommand", th.getMessage());
        wo2<Void> wo2Var = this.c;
        if (wo2Var != null) {
            wo2Var.a(th, 204);
        }
    }
}
