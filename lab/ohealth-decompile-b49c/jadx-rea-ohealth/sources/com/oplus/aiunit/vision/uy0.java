package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.oplus.aiunit.vision.nx1;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.transport.connect.br.EnumCloseType;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class uy0 extends m41 implements Handler.Callback {
    public nx1.c A;
    public volatile int B;
    public volatile boolean C;
    public final Object D;
    public nx1.b E;
    public sy0 v;
    public sy0 w;
    public HandlerThread x;
    public Handler y;
    public hrf z;

    public class a implements hrf {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.hrf
        public void a(k41 k41Var, byte[] bArr) {
            if (k41Var == uy0.this.v) {
                Iterator it = uy0.this.o.iterator();
                while (it.hasNext()) {
                    ((oy5) it.next()).e(uy0.this, bArr);
                }
            } else if (k41Var == uy0.this.w) {
                Iterator it2 = uy0.this.o.iterator();
                while (it2.hasNext()) {
                    ((oy5) it2.next()).d(uy0.this, bArr);
                }
            }
        }
    }

    public class b implements nx1.c {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.nx1.c
        public void a(String str, int i) {
            if (uy0.this.p == null) {
                r6p.b("BRClientDevice", "onBondStateChanged: mBluetoothDevice == null ");
                return;
            }
            String address = uy0.this.p.getAddress();
            r6p.a("BRClientDevice", "onBondStateChanged MAC:" + d7b.a(str) + " state:" + i);
            synchronized (uy0.this.D) {
                try {
                    if (yx1.a.q(str, address)) {
                        if (uy0.this.B == 11 && i == 10) {
                            uy0.this.C = true;
                        }
                        uy0.this.B = i;
                        uy0.this.v.c0(i);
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
                r6p.d("BRClientDevice", "onBluetoothStateChanged: state " + i);
                uy0.this.d0();
            }
        }
    }

    public uy0(Context context, ModuleInfo moduleInfo) {
        super(context, moduleInfo);
        this.z = new a();
        this.A = new b();
        this.B = 10;
        this.C = false;
        this.D = new Object();
        this.E = new c();
        b0();
    }

    private boolean S(boolean z) {
        r6p.a("BRClientDevice", "connect: mConnectionState is : " + this.l + "  mBluetoothDevice " + this.p);
        synchronized (this.j) {
            if (this.l != 3) {
                r6p.k("BRClientDevice", "connect: mConnectionState is : " + this.l + ", return it");
                return false;
            }
            this.l = 1;
            A(false);
            x();
            sy0 sy0Var = this.v;
            EnumCloseType enumCloseType = EnumCloseType.INACTIVE;
            sy0Var.I(enumCloseType);
            this.w.I(enumCloseType);
            Handler handler = this.y;
            if (handler != null) {
                Message messageObtain = Message.obtain(handler, 1, this.p);
                this.y.removeMessages(1);
                this.y.sendMessageDelayed(messageObtain, 500L);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        synchronized (this.D) {
            try {
                BluetoothDevice bluetoothDevice = this.p;
                if (bluetoothDevice != null) {
                    this.B = bluetoothDevice.getBondState();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.m41
    public void B(k41 k41Var, BluetoothDevice bluetoothDevice) {
        if (k41Var == this.v) {
            r6p.a("BRClientDevice", "command connection connected, delay to connect data connection");
            T(bluetoothDevice);
            return;
        }
        r6p.a("BRClientDevice", "data connection connected");
        if (this.v.k() == 2) {
            r6p.a("BRClientDevice", "device connected");
            s(bluetoothDevice);
        }
    }

    @Override // com.oplus.aiunit.vision.m41
    public void C(k41 k41Var, int i) {
        synchronized (this.j) {
            try {
                if (this.l == 3) {
                    r6p.a("BRClientDevice", "onConnectLost, mConnectionState is state none, ignore");
                } else {
                    U(k41Var, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O() {
        if (this.y != null) {
            r6p.a("BRClientDevice", "asyncCloseCommandClientConnection: delay 1s ");
            this.y.sendEmptyMessageDelayed(4, 1000L);
        }
    }

    public int P() {
        r6p.a("BRClientDevice", "close the connection....");
        A(true);
        synchronized (this.j) {
            try {
                r6p.a("BRClientDevice", "start to close the connection : " + this.l);
                int i = this.l;
                if (i != 2 && i != 1) {
                    return i;
                }
                this.l = 4;
                this.y.sendEmptyMessage(3);
                return this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Q() {
        if (this.y != null) {
            r6p.a("BRClientDevice", "asyncCloseDataClientConnection: delay 1s ");
            this.y.sendEmptyMessageDelayed(5, 1000L);
        }
    }

    public final void R(boolean z) {
        if (z) {
            Q();
        } else {
            O();
        }
    }

    public final void T(BluetoothDevice bluetoothDevice) {
        if (this.y != null) {
            r6p.a("BRClientDevice", "delayToConnectClientData: delay 1s");
            this.y.sendMessageDelayed(Message.obtain(this.y, 2, bluetoothDevice), 1000L);
        }
    }

    public final void U(k41 k41Var, int i) {
        sy0 sy0Var = this.v;
        int iK = k41Var == sy0Var ? this.w.k() : sy0Var.k();
        StringBuilder sb = new StringBuilder();
        sb.append(k41Var == this.v ? "data connection state = " : "command connection state = ");
        sb.append(iK);
        r6p.a("BRClientDevice", sb.toString());
        if (iK != 3) {
            if (iK == 2 || iK == 1) {
                this.l = 4;
                R(k41Var == this.v);
                return;
            }
            return;
        }
        c0();
        synchronized (this.D) {
            try {
                if (this.p != null) {
                    r6p.a("BRClientDevice", "doWhichConnectionLost: mBondState " + this.B + ", getBondState " + this.p.getBondState());
                    if (this.p.getBondState() != 12 && this.B == 11) {
                        this.C = true;
                        this.B = 10;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        t(i);
    }

    public final void V() {
        A(true);
        r6p.a("BRClientDevice", "close client command");
        sy0 sy0Var = this.v;
        EnumCloseType enumCloseType = EnumCloseType.ACTIVE;
        sy0Var.I(enumCloseType);
        this.v.Z(201);
        this.w.I(enumCloseType);
        this.w.Z(201);
    }

    public final void W() {
        int iW = this.v.W();
        r6p.a("BRClientDevice", "handleCloseDataClientConnection, commandConnectionState is : " + iW);
        if (iW == 3) {
            synchronized (this.j) {
                r6p.k("BRClientDevice", "handleCloseCommandClientConnection, set to DEVICE_DISCONNECTED");
                this.l = 3;
            }
        }
    }

    public final void X() {
        int iW = this.w.W();
        r6p.a("BRClientDevice", "handleCloseDataClientConnection, dataConnectionState is : " + iW);
        if (iW == 3) {
            synchronized (this.j) {
                r6p.k("BRClientDevice", "handleCloseDataClientConnection, set tp DEVICE_DISCONNECTED");
                this.l = 3;
            }
        }
    }

    public final void Y(BluetoothDevice bluetoothDevice) {
        synchronized (this.j) {
            try {
                if (this.l != 4) {
                    this.v.X(bluetoothDevice);
                } else {
                    r6p.a("BRClientDevice", "handleCommandConnectionConnect: disconnecting stop connect");
                    t(201);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Z(BluetoothDevice bluetoothDevice) {
        this.w.X(bluetoothDevice);
    }

    public final void a0() {
        HandlerThread handlerThread = this.x;
        if (handlerThread != null) {
            handlerThread.quit();
            this.x = null;
        }
        Handler handler = this.y;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.y = null;
        }
    }

    @Override // com.oplus.aiunit.vision.rp5, com.oplus.aiunit.vision.uv9
    public boolean b() {
        if (this.B != 12) {
            d0();
        }
        return this.B == 12;
    }

    public final void b0() {
        sy0 sy0Var = new sy0(this.i);
        this.v = sy0Var;
        sy0Var.J(true);
        this.v.K(this.s);
        this.v.y(this.z);
        this.v.L(m41.t);
        sy0 sy0Var2 = new sy0(this.i);
        this.w = sy0Var2;
        sy0Var2.J(false);
        this.w.K(this.s);
        this.w.y(this.z);
        this.w.L(m41.u);
        HandlerThread handlerThread = new HandlerThread("BRClientDevice");
        this.x = handlerThread;
        handlerThread.start();
        this.y = new Handler(this.x.getLooper(), this);
        nx1.i().e(this.A);
        nx1.i().d(this.E);
        d0();
    }

    @Override // com.oplus.aiunit.vision.rp5, com.oplus.aiunit.vision.uv9
    public boolean c() {
        return (!BluetoothAdapter.getDefaultAdapter().isEnabled() || this.l != 3 || this.p == null || r() || this.C) ? false : true;
    }

    public final void c0() {
        if (this.y != null) {
            r6p.a("BRClientDevice", "removeAsyncMessage: ");
            this.y.removeMessages(2);
            this.y.removeMessages(4);
            this.y.removeMessages(5);
        }
    }

    @Override // com.oplus.aiunit.vision.rp5
    public boolean g() {
        this.C = false;
        return S(false);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                Y((BluetoothDevice) message.obj);
                break;
            case 2:
                Z((BluetoothDevice) message.obj);
                break;
            case 3:
                V();
                break;
            case 4:
                W();
                break;
            case 5:
                X();
                break;
            case 6:
                a0();
                break;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.rp5
    public void i(int i) {
        P();
    }

    @Override // com.oplus.aiunit.vision.rp5
    public ModuleInfo l() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.rp5
    public void q() {
        super.q();
        S(true);
    }

    @Override // com.oplus.aiunit.vision.rp5
    public void u() {
        P();
        nx1.i().n(this.A);
        nx1.i().m(this.E);
        this.v.P(this.z);
        this.w.P(this.z);
        a0();
        this.v.z();
        this.w.z();
    }

    @Override // com.oplus.aiunit.vision.rp5
    public int y(byte[] bArr, wo2<Void> wo2Var) {
        sy0 sy0Var = this.w;
        if (sy0Var != null) {
            return sy0Var.Q(bArr, w1i.b().a(), wo2Var);
        }
        return 306;
    }

    @Override // com.oplus.aiunit.vision.rp5
    public int z(byte[] bArr, wo2<Void> wo2Var) {
        sy0 sy0Var = this.v;
        if (sy0Var != null) {
            return sy0Var.Q(bArr, w1i.b().a(), wo2Var);
        }
        r6p.b("BRClientDevice", "sendMessage: mCommandBRClientConnection is null");
        return super.z(bArr, wo2Var);
    }
}
