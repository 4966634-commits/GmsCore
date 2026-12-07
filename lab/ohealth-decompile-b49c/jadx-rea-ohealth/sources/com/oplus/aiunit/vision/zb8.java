package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.oplus.aiunit.vision.nx1;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import java.util.Iterator;
import java.util.UUID;

/* loaded from: classes12.dex */
public class zb8 extends rp5 {
    public nx1.b A;
    public final long s;
    public yb8 t;
    public volatile boolean u;
    public final Object v;
    public volatile int w;
    public volatile boolean x;
    public final bc8 y;
    public nx1.c z;

    public class a implements bc8 {

        /* renamed from: com.oplus.aiunit.vision.zb8$a$a, reason: collision with other inner class name */
        public class C0587a implements wo2<Void> {

            /* renamed from: com.oplus.aiunit.vision.zb8$a$a$a, reason: collision with other inner class name */
            public class C0588a implements wo2<Void> {
                public C0588a() {
                }

                @Override // com.oplus.aiunit.vision.wo2
                public void a(Throwable th, int i) {
                    r6p.a("GattDevice", "onError: setNotification");
                    zb8.this.i(204);
                }

                @Override // com.oplus.aiunit.vision.wo2
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Void r2) {
                    r6p.a("GattDevice", "onSuccess: ble file setNotification");
                    zb8 zb8Var = zb8.this;
                    zb8Var.s(zb8Var.p);
                }
            }

            public C0587a() {
            }

            @Override // com.oplus.aiunit.vision.wo2
            public void a(Throwable th, int i) {
                r6p.a("GattDevice", "onError: setNotification");
                zb8.this.i(204);
            }

            @Override // com.oplus.aiunit.vision.wo2
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Void r4) {
                if (zb8.this.Z(eyn.c())) {
                    zb8.this.c0(eyn.c(), eyn.b(), true, new C0588a());
                    return;
                }
                r6p.a("GattDevice", "onSuccess: setNotification");
                zb8 zb8Var = zb8.this;
                zb8Var.s(zb8Var.p);
            }
        }

        public a() {
        }

        @Override // com.oplus.aiunit.vision.bc8
        public void a(int i, int i2) {
        }

        @Override // com.oplus.aiunit.vision.bc8
        public void b(UUID uuid, UUID uuid2, byte[] bArr) {
            r6p.a("GattDevice", "onCharacteristicChanged " + im8.a(bArr));
            if (eyn.c().equals(uuid)) {
                Iterator it = zb8.this.o.iterator();
                while (it.hasNext()) {
                    ((oy5) it.next()).d(zb8.this, bArr);
                }
            } else {
                Iterator it2 = zb8.this.o.iterator();
                while (it2.hasNext()) {
                    ((oy5) it2.next()).e(zb8.this, bArr);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.bc8
        public void c(int i, int i2) {
            if (i2 == 0) {
                r6p.a("GattDevice", "onMtuChanged: mtu " + i);
            }
            Iterator it = zb8.this.o.iterator();
            while (it.hasNext()) {
            }
        }

        @Override // com.oplus.aiunit.vision.bc8
        public void d() {
            zb8.this.x();
        }

        @Override // com.oplus.aiunit.vision.bc8
        public void onConnected() {
            synchronized (zb8.this) {
                zb8.this.u = true;
            }
            r6p.d("GattDevice", "onConnected setNotification ");
            zb8.this.c0(eyn.f(), eyn.e(), true, new C0587a());
        }

        @Override // com.oplus.aiunit.vision.bc8
        public void onDisconnected(int i) {
            synchronized (zb8.this) {
                zb8.this.u = false;
            }
            synchronized (zb8.this.v) {
                try {
                    if (zb8.this.p != null) {
                        r6p.a("GattDevice", "onDisconnected: mBondState " + zb8.this.w + ", getBondState " + zb8.this.p.getBondState());
                        if (zb8.this.p.getBondState() != 12 && zb8.this.w == 11) {
                            zb8.this.x = true;
                            zb8.this.w = 10;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zb8.this.t(i);
        }
    }

    public class b implements nx1.c {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.nx1.c
        public void a(String str, int i) {
            if (zb8.this.p == null) {
                r6p.b("GattDevice", "onBondStateChanged: mBluetoothDevice == null ");
                return;
            }
            String address = zb8.this.p.getAddress();
            r6p.a("GattDevice", "onBondStateChanged: MAC:" + d7b.a(str) + " state:" + i);
            synchronized (zb8.this.v) {
                try {
                    if (yx1.a.q(str, address)) {
                        if (zb8.this.t != null) {
                            zb8.this.t.O(i);
                        }
                        if (zb8.this.w == 11 && i == 10) {
                            zb8.this.x = true;
                            zb8.this.X(201, true);
                        }
                        zb8.this.w = i;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class c implements nx1.b {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.nx1.b
        public void d(int i) {
            if (i == 12) {
                r6p.d("GattDevice", "onBluetoothStateChanged: state " + i);
                zb8.this.d0();
            }
        }
    }

    public class d implements wo2<Void> {
        public final /* synthetic */ wo2 a;

        public d(wo2 wo2Var) {
            this.a = wo2Var;
        }

        @Override // com.oplus.aiunit.vision.wo2
        public void a(Throwable th, int i) {
            r6p.b("GattDevice", "onError: wrte error " + i);
            this.a.a(th, i);
        }

        @Override // com.oplus.aiunit.vision.wo2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r3) {
            r6p.a("GattDevice", "onSuccess: write success");
            this.a.onSuccess(r3);
        }
    }

    public class e implements wo2<Void> {
        public final /* synthetic */ wo2 a;

        public e(wo2 wo2Var) {
            this.a = wo2Var;
        }

        @Override // com.oplus.aiunit.vision.wo2
        public void a(Throwable th, int i) {
            r6p.b("GattDevice", "sendData onError: wrte error " + i);
            this.a.a(th, i);
        }

        @Override // com.oplus.aiunit.vision.wo2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r3) {
            r6p.a("GattDevice", "sendData onSuccess: write success");
            this.a.onSuccess(r3);
        }
    }

    public zb8(Context context, ModuleInfo moduleInfo, long j) {
        super(context, moduleInfo);
        this.u = false;
        this.v = new Object();
        this.w = 10;
        this.x = false;
        this.y = new a();
        this.z = new b();
        this.A = new c();
        this.s = j;
        a0();
    }

    private void a0() {
        ModuleInfo moduleInfo = this.k;
        if (moduleInfo == null) {
            r6p.b("GattDevice", "init: module == null");
            return;
        }
        if (!moduleInfo.isMainModule()) {
            r6p.d("GattDevice", "init: stub module");
            return;
        }
        r6p.d("GattDevice", "init: main module");
        nx1.i().e(this.z);
        nx1.i().d(this.A);
        d0();
    }

    public final boolean W(boolean z) {
        r6p.d("GattDevice", "begin connect");
        if (b0()) {
            r6p.d("GattDevice", "is connected not need connect");
            return false;
        }
        A(false);
        return Y();
    }

    public void X(int i, boolean z) {
        A(i == 201);
        yb8 yb8Var = this.t;
        if (yb8Var != null) {
            yb8Var.I(i, z);
        }
    }

    public final boolean Y() {
        r6p.d("GattDevice", "begin gattConnect");
        BluetoothDevice bluetoothDevice = this.p;
        if (bluetoothDevice == null) {
            r6p.b("GattDevice", "gattConnect: bluetoothDevice == null");
            return false;
        }
        if (this.t == null) {
            this.t = new yb8(this.i, bluetoothDevice, this.y, this.s);
        }
        return this.t.F();
    }

    public boolean Z(UUID uuid) {
        yb8 yb8Var;
        if (!this.u || (yb8Var = this.t) == null) {
            return false;
        }
        return yb8Var.N(uuid);
    }

    @Override // com.oplus.aiunit.vision.rp5, com.oplus.aiunit.vision.uv9
    public boolean b() {
        ModuleInfo moduleInfo = this.k;
        if (moduleInfo == null || !moduleInfo.isMainModule()) {
            return super.b();
        }
        if (this.w != 12) {
            d0();
        }
        return this.w == 12;
    }

    public boolean b0() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.rp5, com.oplus.aiunit.vision.uv9
    public boolean c() {
        if (!BluetoothAdapter.getDefaultAdapter().isEnabled()) {
            r6p.a("GattDevice", "isNeedRetry: bluetooth not enable ");
            return false;
        }
        if (this.l != 3) {
            r6p.a("GattDevice", "isNeedRetry: mConnectionState " + this.l);
            return false;
        }
        if (this.p == null) {
            r6p.a("GattDevice", "isNeedRetry: mBluetoothDevice == null ");
            return false;
        }
        r6p.a("GattDevice", "isNeedRetry: isActiveDisconnect " + r() + ",mCancelBond " + this.x);
        return (r() || this.x) ? false : true;
    }

    public void c0(UUID uuid, UUID uuid2, boolean z, wo2<Void> wo2Var) {
        yb8 yb8Var;
        if (this.u && (yb8Var = this.t) != null) {
            yb8Var.f0(uuid, uuid2, z, wo2Var);
        } else if (wo2Var != null) {
            wo2Var.a(new RuntimeException("Not connected"), 202);
        }
    }

    public final void d0() {
        synchronized (this.v) {
            try {
                BluetoothDevice bluetoothDevice = this.p;
                if (bluetoothDevice != null) {
                    this.w = bluetoothDevice.getBondState();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e0(UUID uuid, UUID uuid2, byte[] bArr, wo2<Void> wo2Var) {
        yb8 yb8Var;
        if (this.u && (yb8Var = this.t) != null) {
            yb8Var.m0(uuid, uuid2, bArr, wo2Var);
        } else if (wo2Var != null) {
            wo2Var.a(new RuntimeException("Not connected"), 202);
        }
    }

    @Override // com.oplus.aiunit.vision.rp5
    public boolean g() {
        this.x = false;
        return W(false);
    }

    @Override // com.oplus.aiunit.vision.rp5
    public void i(int i) {
        X(i, false);
    }

    @Override // com.oplus.aiunit.vision.rp5
    public ModuleInfo l() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.rp5
    public void q() {
        super.q();
        W(true);
    }

    @Override // com.oplus.aiunit.vision.rp5
    public void u() {
        h();
        ModuleInfo moduleInfo = this.k;
        if (moduleInfo != null && moduleInfo.isMainModule()) {
            nx1.i().n(this.z);
            nx1.i().m(this.A);
        }
        yb8 yb8Var = this.t;
        if (yb8Var != null) {
            yb8Var.a0();
        }
    }

    @Override // com.oplus.aiunit.vision.rp5
    public int y(byte[] bArr, wo2<Void> wo2Var) {
        if (this.t == null) {
            return super.y(bArr, wo2Var);
        }
        e0(eyn.c(), eyn.d(), bArr, new e(wo2Var));
        return 0;
    }

    @Override // com.oplus.aiunit.vision.rp5
    public int z(byte[] bArr, wo2<Void> wo2Var) {
        if (this.t == null) {
            return super.z(bArr, wo2Var);
        }
        e0(eyn.f(), eyn.g(), bArr, new d(wo2Var));
        return 0;
    }
}
