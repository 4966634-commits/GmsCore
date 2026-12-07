package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.C;
import androidx.media3.exoplayer.ExoPlayer;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.nx1;
import com.oplus.aiunit.vision.zn1;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.UUID;

/* loaded from: classes12.dex */
public class yb8 implements Handler.Callback {
    public final Context i;
    public final BluetoothDevice j;
    public final bc8 k;
    public final long n;
    public volatile long q;
    public final zn1 s;
    public BluetoothGatt u;
    public boolean v;
    public nx1.b w;
    public final BluetoothManager z;
    public final Queue<xb8> l = new ArrayDeque();
    public boolean o = false;
    public volatile int p = 3;
    public volatile boolean r = false;
    public xb8 t = null;
    public boolean x = false;
    public long y = 0;
    public final Runnable A = new a();
    public final Runnable B = new b();
    public final Runnable C = new c();
    public zn1.d D = new d();
    public final BluetoothGattCallback E = new g();
    public final Handler m = new Handler(Looper.getMainLooper(), this);

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yb8.this.S();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r6p.d("GattConnection", "delay 200ms to do gattConnect");
            yb8.this.b0();
            yb8.this.K();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yb8.this.x = true;
            yb8.this.m.removeCallbacks(yb8.this.C);
            if (yb8.this.k != null) {
                yb8.this.k.onConnected();
            }
        }
    }

    public class d implements zn1.d {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.zn1.d
        public void a(BluetoothDevice bluetoothDevice, int i) {
            r6p.d("GattConnection", "onScanResult: result " + i);
            if (yb8.this.p != 1) {
                r6p.a("GattConnection", "onScanResult: connectStateNot connecting");
                return;
            }
            if (i != 0) {
                r6p.a("GattConnection", "onScanResult: device not fount ");
                yb8.this.D();
                return;
            }
            SystemClock.sleep(500L);
            if (BluetoothAdapter.getDefaultAdapter().isEnabled()) {
                yb8.this.G();
            } else {
                r6p.a("GattConnection", "onScanResult: bluetooth not enable");
                yb8.this.H(304);
            }
        }
    }

    public class e implements nx1.b {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.nx1.b
        public void d(int i) {
            r6p.d("GattConnection", "onBluetoothStateChanged: " + i);
            if (i == 10 || i == 13) {
                yb8.this.j0();
                yb8.this.k0();
                yb8.this.D();
            }
        }
    }

    public class f implements wo2<Void> {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.wo2
        public void a(Throwable th, int i) {
        }

        @Override // com.oplus.aiunit.vision.wo2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r3) {
            if (yb8.this.o) {
                r6p.d("GattConnection", "discoverServices: force disconnect");
                return;
            }
            yb8.this.B(2);
            eyn.a(yb8.this);
            yb8.this.r = true;
            yb8.this.x = false;
            eyn.a(yb8.this);
            if (yb8.this.c0()) {
                yb8.this.m.postDelayed(yb8.this.C, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            } else {
                yb8.this.C.run();
            }
        }
    }

    public class g extends BluetoothGattCallback {

        public class a implements Runnable {
            public final /* synthetic */ byte[] i;
            public final /* synthetic */ int j;

            public a(byte[] bArr, int i) {
                this.i = bArr;
                this.j = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                yb8.this.Q(this.i, this.j);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ int i;

            public b(int i) {
                this.i = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                yb8.this.R(this.i);
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ BluetoothGattCharacteristic i;
            public final /* synthetic */ byte[] j;

            public c(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
                this.i = bluetoothGattCharacteristic;
                this.j = bArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                yb8.this.P(this.i.getService().getUuid(), this.i.getUuid(), this.j);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ int i;
            public final /* synthetic */ BluetoothGatt j;
            public final /* synthetic */ int k;

            public d(int i, BluetoothGatt bluetoothGatt, int i2) {
                this.i = i;
                this.j = bluetoothGatt;
                this.k = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                int i = this.i;
                if (i > 23) {
                    i -= 3;
                }
                zsn.e().a(this.j.getDevice().getAddress(), i);
                if (yb8.this.r && !yb8.this.x) {
                    yb8.this.m.removeCallbacks(yb8.this.C);
                    yb8.this.C.run();
                }
                yb8.this.V(this.i, this.k);
            }
        }

        public class e implements Runnable {
            public final /* synthetic */ int i;

            public e(int i) {
                this.i = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                yb8.this.U(this.i);
            }
        }

        public class f implements Runnable {
            public final /* synthetic */ int i;
            public final /* synthetic */ int j;

            public f(int i, int i2) {
                this.i = i;
                this.j = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                yb8.this.T(this.i, this.j);
            }
        }

        /* renamed from: com.oplus.aiunit.vision.yb8$g$g, reason: collision with other inner class name */
        public class RunnableC0585g implements Runnable {
            public final /* synthetic */ BluetoothGatt i;
            public final /* synthetic */ int j;

            public RunnableC0585g(BluetoothGatt bluetoothGatt, int i) {
                this.i = bluetoothGatt;
                this.j = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<BluetoothGattService> it = this.i.getServices().iterator();
                while (it.hasNext()) {
                    r6p.d("GattConnection", it.next().getUuid().toString());
                }
                yb8.this.W(this.j);
            }
        }

        public g() {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            if (bluetoothGattCharacteristic != null) {
                r6p.a("GattConnection", "onCharacteristicChanged:mProperties " + bluetoothGattCharacteristic.getProperties() + ",value = " + im8.a(bluetoothGattCharacteristic.getValue()));
                yb8.this.m.post(new c(bluetoothGattCharacteristic, yb8.this.C(bluetoothGattCharacteristic)));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            if (bluetoothGattCharacteristic != null) {
                r6p.a("GattConnection", "onCharacteristicRead:mProperties " + bluetoothGattCharacteristic.getProperties() + ",value = " + bluetoothGattCharacteristic.getValue() + ", status " + i);
            }
            yb8.this.m.post(new a(yb8.this.C(bluetoothGattCharacteristic), i));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            if (bluetoothGattCharacteristic != null) {
                r6p.a("GattConnection", "onCharacteristicWrite:mProperties " + bluetoothGattCharacteristic.getProperties() + ",value = " + bluetoothGattCharacteristic.getValue() + ", status " + i);
            }
            yb8.this.m.post(new b(i));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = 0;
            if (yb8.this.q > 0) {
                j = jCurrentTimeMillis - yb8.this.q;
                yb8.this.q = -1L;
            }
            r6p.d("GattConnection", "onConnectionStateChange:status " + i + ", newState = " + i2 + ",connect time " + j);
            yb8.this.j0();
            yb8.this.m.post(new f(i2, i));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            if (bluetoothGattDescriptor != null) {
                r6p.d("GattConnection", "onDescriptorWrite:value " + bluetoothGattDescriptor.getValue() + ", status = " + i);
            }
            yb8.this.m.post(new e(i));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
            r6p.d("GattConnection", "onMtuChanged new mtu: " + i + ", status " + i2);
            yb8.this.m.post(new d(i, bluetoothGatt, i2));
            super.onMtuChanged(bluetoothGatt, i, i2);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
            r6p.d("GattConnection", "onServicesDiscovered:status = " + i);
            yb8.this.m.post(new RunnableC0585g(bluetoothGatt, i));
        }
    }

    public yb8(Context context, BluetoothDevice bluetoothDevice, bc8 bc8Var, long j) {
        this.i = context;
        this.j = bluetoothDevice;
        this.k = bc8Var;
        this.n = j;
        this.s = new zn1(context);
        this.z = (BluetoothManager) context.getSystemService("bluetooth");
        Z();
    }

    public final synchronized void B(int i) {
        this.p = i;
    }

    public final byte[] C(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return (bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getValue() == null) ? new byte[0] : (byte[]) bluetoothGattCharacteristic.getValue().clone();
    }

    public final void D() {
        E(210);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void E(int i) {
        bc8 bc8Var;
        r6p.d("GattConnection", "gatt Closing..., reason = " + i);
        this.m.removeCallbacks(this.C);
        this.s.g();
        if (this.u != null) {
            j0();
            k0();
            synchronized (this.l) {
                while (!this.l.isEmpty()) {
                    try {
                        xb8 xb8VarPoll = this.l.poll();
                        if (xb8VarPoll != null) {
                            xb8VarPoll.c(new RuntimeException("Got disconnected"));
                        }
                    } finally {
                    }
                }
            }
            xb8 xb8Var = this.t;
            if (xb8Var != null) {
                xb8Var.c(new RuntimeException("Got disconnected"));
                this.t = null;
            }
            synchronized (this) {
                try {
                    if (this.u != null) {
                        this.y = System.currentTimeMillis();
                        try {
                            this.u.disconnect();
                        } catch (Throwable th) {
                            r6p.d("GattConnection", "BluetoothGatt.disconnect() error: " + th);
                        }
                        try {
                            this.u.close();
                        } catch (Throwable th2) {
                            r6p.d("GattConnection", "BluetoothGatt.close() error: " + th2);
                        }
                        this.u = null;
                    }
                } finally {
                }
            }
        }
        synchronized (this) {
        }
        r6p.d("GattConnection", "clear gatt now...");
        int i2 = this.p;
        B(3);
        if (i2 != 3 && (bc8Var = this.k) != null) {
            bc8Var.onDisconnected(i);
        }
    }

    public boolean F() {
        if (this.p == 1 || this.p == 2) {
            return false;
        }
        B(1);
        bc8 bc8Var = this.k;
        if (bc8Var != null) {
            bc8Var.d();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.y;
        long j = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        if (jCurrentTimeMillis < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS && jCurrentTimeMillis > 0) {
            j = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS - jCurrentTimeMillis;
        } else if (jCurrentTimeMillis > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            j = 0;
        }
        r6p.d("GattConnection", "connect: delay " + j);
        this.m.postDelayed(this.B, j);
        return true;
    }

    public final void G() {
        h0(this.n);
        this.q = System.currentTimeMillis();
        this.u = this.j.connectGatt(this.i, false, this.E, 2);
    }

    public void H(int i) {
        I(i, false);
    }

    public void I(int i, boolean z) {
        r6p.d("GattConnection", "begin disconnect:mExecutingCommand = " + this.t + ", reason = " + i + ",directDisconnect " + z);
        this.o = true;
        b0();
        if (this.t == null || z) {
            L(i);
        } else {
            r6p.k("GattConnection", "Waiting for current command to finish");
        }
    }

    public final void J() {
        e0(new ac8(new f()));
    }

    public final void K() {
        if (BluetoothAdapter.getDefaultAdapter().isEnabled()) {
            g0();
        } else {
            r6p.b("GattConnection", "Bluetooth is not enabled, just wait for it to be enabled!");
            H(304);
        }
    }

    public final void L(int i) {
        E(i);
    }

    public final BluetoothGattCharacteristic M(UUID uuid, UUID uuid2) {
        BluetoothGatt bluetoothGatt = this.u;
        BluetoothGattService service = bluetoothGatt != null ? bluetoothGatt.getService(uuid) : null;
        if (service != null) {
            BluetoothGattCharacteristic characteristic = service.getCharacteristic(uuid2);
            if (characteristic != null) {
                return characteristic;
            }
            r6p.a("GattConnection", "Characteristic not found: " + uuid2);
        } else {
            r6p.d("GattConnection", "Service not found: " + uuid);
        }
        return null;
    }

    public boolean N(UUID uuid) {
        BluetoothGatt bluetoothGatt = this.u;
        return (bluetoothGatt == null || bluetoothGatt.getService(uuid) == null) ? false : true;
    }

    public void O(int i) {
        if (i == 11 && this.m.hasMessages(100)) {
            k0();
            i0(30000L);
        }
    }

    public final void P(UUID uuid, UUID uuid2, byte[] bArr) {
        bc8 bc8Var;
        if (this.u == null || (bc8Var = this.k) == null) {
            return;
        }
        bc8Var.b(uuid, uuid2, bArr);
    }

    public final void Q(byte[] bArr, int i) {
        if (this.t == null) {
            return;
        }
        r6p.d("GattConnection", "Characteristic read (status = " + i + "), " + bArr.length + Consistents.SPLIT_DOS + im8.a(bArr));
        if (i == 0) {
            this.t.d(bArr);
            X();
        }
    }

    public final void R(int i) {
        if (this.t == null) {
            return;
        }
        r6p.d("GattConnection", "Characteristic written (status = " + i + ")");
        if (i == 0) {
            this.t.f();
            X();
        }
    }

    public final void S() {
        r6p.d("GattConnection", "Connection too long notify error");
        E(209);
    }

    public final void T(int i, int i2) {
        if (i == 2) {
            r6p.d("GattConnection", "STATE_CONNECTED, and gatt status = " + i2);
            if (this.v) {
                r6p.a("GattConnection", "onConnectionStateChange: not need discoverService");
                return;
            }
            this.r = false;
            this.v = true;
            this.o = false;
            J();
        } else if (i == 0) {
            r6p.d("GattConnection", "STATE_DISCONNECTED, and gatt status = " + i2);
            if (i2 != 0) {
                r6p.d("GattConnection", "Disconnected with an error code. (Don't) Remove bond here.");
            }
            k0();
            D();
        } else {
            r6p.b("GattConnection", "Unknown connection state!");
        }
        bc8 bc8Var = this.k;
        if (bc8Var != null) {
            bc8Var.a(i, i2);
        }
    }

    public final void U(int i) {
        if (this.t == null) {
            return;
        }
        r6p.d("GattConnection", "Descriptor written (status = " + i + ")");
        if (i == 0) {
            this.t.b();
            X();
        }
    }

    public final void V(int i, int i2) {
        bc8 bc8Var = this.k;
        if (bc8Var != null) {
            bc8Var.c(i, i2);
        }
    }

    public final void W(int i) {
        r6p.d("GattConnection", "mExecutingCommand = " + this.t);
        xb8 xb8Var = this.t;
        if (xb8Var != null && i == 0) {
            xb8Var.e();
            X();
        }
    }

    public final void X() {
        xb8 xb8VarPoll;
        r6p.d("GattConnection", "Command succeeded, mIsForceDisconnect = " + this.o);
        k0();
        if (this.o) {
            this.o = false;
            this.t = null;
            L(201);
            return;
        }
        synchronized (this.l) {
            xb8VarPoll = this.l.poll();
            this.t = xb8VarPoll;
        }
        if (xb8VarPoll == null) {
            r6p.d("GattConnection", "No command in queue");
            return;
        }
        r6p.d("GattConnection", "Executing queued command: " + this.t.getClass().getSimpleName());
        i0(30000L);
        this.t.a(this.u);
    }

    public final void Y() {
        r6p.d("GattConnection", "Timed out!");
        xb8 xb8Var = this.t;
        if (xb8Var != null) {
            xb8Var.c(new RuntimeException("Timeout"));
            this.t = null;
            r6p.d("GattConnection", "execute command error, disconnect");
        }
        E(208);
    }

    public final void Z() {
        if (this.w == null) {
            this.w = new e();
            nx1.i().d(this.w);
        }
    }

    public void a0() {
        l0();
    }

    public final void b0() {
        this.m.removeCallbacks(this.B);
    }

    public final boolean c0() {
        if (this.u.requestMtu(512)) {
            r6p.a("GattConnection", "Succeed to requestMtu");
            return true;
        }
        r6p.b("GattConnection", "Failed to requestMtu");
        return false;
    }

    public final void d0() {
        k0();
        synchronized (this.l) {
            this.l.clear();
        }
        this.t = null;
    }

    public final synchronized void e0(xb8 xb8Var) {
        r6p.d("GattConnection", "runCommand:mIsForceDisconnect = " + this.o);
        if (this.u == null) {
            xb8Var.c(new RuntimeException("Disconnected Gatt == null"));
            return;
        }
        if (this.o) {
            r6p.d("GattConnection", "Rejecting new command since we're disconnecting");
            xb8Var.c(new RuntimeException("Disconnecting"));
        } else if (this.t == null) {
            r6p.d("GattConnection", "Starting command directly: " + xb8Var.getClass().getSimpleName());
            this.t = xb8Var;
            i0(30000L);
            xb8Var.a(this.u);
        } else {
            r6p.d("GattConnection", "Queuing command");
            synchronized (this.l) {
                this.l.add(xb8Var);
            }
        }
    }

    public void f0(UUID uuid, UUID uuid2, boolean z, wo2<Void> wo2Var) {
        r6p.a("GattConnection", "Set notification: " + uuid + " / " + uuid2);
        BluetoothGattCharacteristic bluetoothGattCharacteristicM = M(uuid, uuid2);
        if (bluetoothGattCharacteristicM != null) {
            e0(new cc8(bluetoothGattCharacteristicM, true, z, wo2Var));
            return;
        }
        r6p.b("GattConnection", "Setting notification failed!");
        if (wo2Var != null) {
            wo2Var.a(new RuntimeException("Didn't find characteristic!"), 203);
        }
    }

    public final synchronized void g0() {
        if (this.j == null) {
            r6p.b("GattConnection", "startActiveConnect: Device is null");
            return;
        }
        r6p.d("GattConnection", "startActiveConnect: Device:" + d7b.a(this.j.getAddress()) + " connectState:" + this.p);
        if (this.p != 1) {
            r6p.b("GattConnection", "startActiveConnect: connect state not connecting");
            return;
        }
        this.v = false;
        d0();
        G();
    }

    public final void h0(long j) {
        r6p.d("GattConnection", "startConnectGattTimeout, timeoutTime: " + j + ", mHandler = " + this.m);
        this.m.removeCallbacks(this.A);
        this.m.postDelayed(this.A, j);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 100) {
            return false;
        }
        Y();
        return false;
    }

    public final void i0(long j) {
        r6p.d("GattConnection", "Starting timeout");
        this.m.sendEmptyMessageDelayed(100, j);
    }

    public void j0() {
        this.m.removeCallbacks(this.A);
    }

    public final void k0() {
        r6p.d("GattConnection", "Canceling timeout");
        this.m.removeMessages(100);
    }

    public final void l0() {
        if (this.w != null) {
            nx1.i().m(this.w);
            this.w = null;
        }
    }

    public void m0(UUID uuid, UUID uuid2, byte[] bArr, wo2<Void> wo2Var) {
        r6p.a("GattConnection", "write: " + uuid + " / " + uuid2);
        BluetoothGattCharacteristic bluetoothGattCharacteristicM = M(uuid, uuid2);
        if (bluetoothGattCharacteristicM != null) {
            e0(new dc8(bluetoothGattCharacteristicM, bArr, wo2Var));
            return;
        }
        r6p.d("GattConnection", "Write failed!");
        if (wo2Var != null) {
            wo2Var.a(new RuntimeException("Write failed. Didn't find characteristic!"), 203);
        }
    }
}
