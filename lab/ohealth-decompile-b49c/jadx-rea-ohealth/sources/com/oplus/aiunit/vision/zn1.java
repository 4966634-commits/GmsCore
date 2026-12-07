package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes12.dex */
public class zn1 {
    public final Context a;
    public boolean b;
    public d c;
    public BluetoothDevice f;
    public boolean d = false;
    public Handler e = new Handler(Looper.getMainLooper());
    public BluetoothAdapter.LeScanCallback h = new a();
    public Runnable i = new b();
    public ScanCallback j = new c();
    public ScanSettings g = new ScanSettings.Builder().setScanMode(2).build();

    public class a implements BluetoothAdapter.LeScanCallback {
        public a() {
        }

        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
            zn1.this.e(bluetoothDevice);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zn1.this.h();
            if (zn1.this.c != null) {
                zn1 zn1Var = zn1.this;
                zn1Var.f(zn1Var.c, null, 1);
                zn1.this.c = null;
            }
        }
    }

    public class c extends ScanCallback {
        public c() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            super.onScanFailed(i);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, ScanResult scanResult) {
            super.onScanResult(i, scanResult);
            if (scanResult != null) {
                zn1.this.e(scanResult.getDevice());
            }
        }
    }

    public interface d {
        void a(BluetoothDevice bluetoothDevice, int i);
    }

    public zn1(Context context) {
        this.a = context.getApplicationContext();
    }

    public final void e(BluetoothDevice bluetoothDevice) {
        synchronized (this) {
            try {
                if (this.d) {
                    r6p.a("BleScanHelper", "checkIsTargetDevice: already ");
                    return;
                }
                if (bluetoothDevice.equals(this.f)) {
                    synchronized (this) {
                        this.d = true;
                    }
                    r6p.d("BleScanHelper", "checkIsTargetDevice: find target device");
                    h();
                    d dVar = this.c;
                    if (dVar != null) {
                        f(dVar, bluetoothDevice, 0);
                        this.c = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(d dVar, BluetoothDevice bluetoothDevice, int i) {
        if (dVar != null) {
            dVar.a(bluetoothDevice, i);
        }
    }

    public synchronized void g() {
        this.c = null;
        h();
    }

    public void h() {
        this.b = false;
        this.e.removeCallbacks(this.i);
        r6p.d("BleScanHelper", "stopScan ");
        i();
    }

    public final void i() {
        if (BluetoothAdapter.getDefaultAdapter().isEnabled()) {
            try {
                BluetoothLeScanner bluetoothLeScanner = BluetoothAdapter.getDefaultAdapter().getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan(this.j);
                }
            } catch (Exception e) {
                r6p.b("BleScanHelper", "stopScanInternal: " + e.getMessage());
            }
        }
    }
}
