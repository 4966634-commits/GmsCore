package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothGatt;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes12.dex */
public class ac8 extends xb8 {
    public wo2<Void> a;
    public boolean b = false;

    public class a implements Runnable {
        public final /* synthetic */ BluetoothGatt i;

        public a(BluetoothGatt bluetoothGatt) {
            this.i = bluetoothGatt;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ac8.this.b) {
                return;
            }
            ac8.this.i(this.i);
        }
    }

    public ac8(wo2<Void> wo2Var) {
        this.a = wo2Var;
    }

    @Override // com.oplus.aiunit.vision.xb8
    public void a(BluetoothGatt bluetoothGatt) {
        (Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler()).postDelayed(new a(bluetoothGatt), 1600L);
    }

    @Override // com.oplus.aiunit.vision.xb8
    public void c(Throwable th) {
        this.a.a(th, 207);
        this.b = true;
    }

    @Override // com.oplus.aiunit.vision.xb8
    public void e() {
        this.a.onSuccess(null);
    }

    public final void i(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt == null || !bluetoothGatt.discoverServices()) {
            r6p.k("GattDiscoverServicesCommand", "Discover services did not successfully start! gatt = " + bluetoothGatt);
        }
    }
}
