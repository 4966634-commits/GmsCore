package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSDisconnectStatus;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import com.lifesense.plugin.ble.data.other.TimePeriod;
import com.lifesense.plugin.ble.data.tracker.ATGattServiceType;
import java.util.LinkedList;
import java.util.Queue;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@SuppressLint({"DefaultLocale", "NewApi"})
/* loaded from: classes7.dex */
public abstract class u9q extends a9q implements b6q, saq {
    public v6q A;
    public LSDisconnectStatus B;
    public String C;
    public ATGattServiceType D;
    public int E;
    public Handler F;
    public HandlerThread G;
    public LSUpgradeState H;
    public boolean I;
    public e5q J;
    public boolean K;
    public naq L;
    public int M;
    public Queue N;
    public Runnable O;
    public Runnable P;
    public Runnable Q;
    public Context u;
    public String v;
    public boolean w;
    public com.lifesense.plugin.ble.device.a.c x;
    public com.lifesense.plugin.ble.device.proto.a y;
    public Queue z;

    public u9q(String str) {
        super(str);
        this.O = new y9q(this);
        this.P = new caq(this);
        this.Q = new gaq(this);
        this.v = str;
        if (!TextUtils.isEmpty(str)) {
            this.v = new String(str).replace(":", "").toUpperCase();
        }
        HandlerThread handlerThread = new HandlerThread("WorkerHandler[" + this.v + "]");
        this.G = handlerThread;
        handlerThread.start();
        this.F = new iaq(this, this.G.getLooper());
        this.G.setPriority(10);
        super.S(this);
    }

    @SuppressLint({"NewApi"})
    private void w0() {
        this.B = null;
        this.n = com.lifesense.plugin.ble.a.a.o.Unknown;
        this.h = LSConnectState.Unknown;
        this.m = false;
        this.j = false;
        this.k = null;
        this.p = 0L;
        this.M = 0;
        super.S(this);
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void B(String str) {
        if (K0()) {
            m(j(str, "no permission to handle reconnect request,has stop!" + str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            return;
        }
        if (this.G == null) {
            m(j(this.f, "failed to post device reconnect message,has stop", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            return;
        }
        I0();
        this.x = com.lifesense.plugin.ble.device.a.c.FREE;
        G();
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void C(UUID uuid, UUID uuid2, byte[] bArr) {
        naq naqVar = this.L;
        if (naqVar != null) {
            naqVar.f(uuid, uuid2, bArr);
        }
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void D(daq daqVar) {
        if (daqVar == null || daqVar.i() == null) {
            return;
        }
        m(j(this.g, "write timeout >> " + daqVar.i().k(), com.lifesense.plugin.ble.b.a.a.Write_Timeout, d5q.k(daqVar.i().j()), true));
    }

    @Override // com.oplus.aiunit.vision.z9q
    public String E() {
        return null;
    }

    public void G0() {
        Handler handler;
        if (this.G == null || (handler = this.F) == null) {
            return;
        }
        handler.removeCallbacks(this.P);
        this.F.postDelayed(this.P, 60000L);
    }

    public void H0() {
        Handler handler;
        if (this.G == null || (handler = this.F) == null) {
            return;
        }
        handler.removeCallbacks(this.Q);
        this.F.postDelayed(this.Q, 120000L);
    }

    @Override // com.oplus.aiunit.vision.z9q
    public String I() {
        try {
            com.lifesense.plugin.ble.device.proto.a aVar = this.y;
            return (aVar == null || TextUtils.isEmpty(aVar.toString())) ? AbstractJsonLexerKt.NULL : new String(this.y.toString()).replace('_', '/').replace("XOR", "default").toLowerCase();
        } catch (Exception unused) {
            return "exception";
        }
    }

    public void I0() {
        this.I = true;
        Handler handler = this.F;
        if (handler != null) {
            handler.removeCallbacks(this.O);
        }
    }

    public void J0() {
        Handler handler = this.F;
        if (handler != null) {
            handler.removeCallbacks(this.P);
            this.F.removeCallbacks(this.O);
            this.F.removeCallbacks(this.Q);
        }
    }

    public synchronized boolean K0() {
        if (this.j) {
            if (this.o) {
                return true;
            }
        }
        return false;
    }

    public LSUpgradeState L0() {
        saq saqVarR = lbq.s().R(this.g);
        if (saqVarR != null && saqVarR.h() == LSConnectState.ConnectSuccess) {
            return saqVarR.d();
        }
        return null;
    }

    public synchronized void O0(Context context, String str, Queue queue) {
        this.u = context;
        this.x = com.lifesense.plugin.ble.device.a.c.FREE;
        this.y = com.lifesense.plugin.ble.device.proto.a.FREE;
        this.h = LSConnectState.Unknown;
        this.j = false;
        this.g = str.toUpperCase();
        this.N = queue;
    }

    public void P0(LSConnectState lSConnectState) {
        this.h = lSConnectState;
    }

    public synchronized void Q0(LSDisconnectStatus lSDisconnectStatus) {
        try {
            if (LSDisconnectStatus.Close == lSDisconnectStatus) {
                this.l = null;
                l5q.p().A(this.f, this.k, false);
            }
            if (this.o) {
                return;
            }
            this.l = null;
            m(k("cancel gatt connection with status =" + lSDisconnectStatus + "; current flow=" + I(), 3));
            this.o = true;
            l5q.p().t(this.k, this.f, false);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void T0(String str, LSDeviceInfo lSDeviceInfo, Context context) {
        try {
            this.u = context;
            this.x = com.lifesense.plugin.ble.device.a.c.FREE;
            this.y = com.lifesense.plugin.ble.device.proto.a.FREE;
            this.h = LSConnectState.Unknown;
            this.j = false;
            this.K = false;
            this.p = 0L;
            if (context != null) {
                new IntentFilter().addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            }
            if (str == null || str.length() <= 0 || lSDeviceInfo == null) {
                this.i = null;
                this.g = null;
            } else {
                this.i = lSDeviceInfo;
                this.f = str.toUpperCase();
                this.g = str.toUpperCase();
                o8q.t().K(this.g, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void U0(String str, Queue queue, naq naqVar, com.lifesense.plugin.ble.device.a.c cVar) {
        try {
            w0();
            this.x = com.lifesense.plugin.ble.device.a.c.SYNCING;
            if (cVar != null) {
                this.x = cVar;
            }
            this.K = false;
            this.o = false;
            this.h = LSConnectState.Connecting;
            this.f = str.toUpperCase();
            this.L = naqVar;
            LinkedList linkedList = new LinkedList(queue);
            this.z = linkedList;
            this.D = ATGattServiceType.All;
            v6q v6qVar = (v6q) linkedList.remove();
            this.A = v6qVar;
            this.y = v6qVar.a();
            BluetoothDevice bluetoothDeviceN = p6q.p().n(this.f);
            if (bluetoothDeviceN == null) {
                bluetoothDeviceN = p6q.p().J(this.f);
            }
            l5q.p().w(this.f, this.i, bluetoothDeviceN, this.t);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void V0(byte[] bArr, UUID uuid, UUID uuid2, int i, int i2, com.lifesense.plugin.ble.a.a.u uVar) throws Throwable {
        u9q u9qVar;
        Throwable th;
        try {
            try {
                com.lifesense.plugin.ble.b.a.a aVar = com.lifesense.plugin.ble.b.a.a.Write_Response;
                if (1 == i) {
                    try {
                        aVar = com.lifesense.plugin.ble.b.a.a.Write_No_Response;
                    } catch (Throwable th2) {
                        th = th2;
                        u9qVar = this;
                        throw th;
                    }
                }
                com.lifesense.plugin.ble.b.a.a aVar2 = aVar;
                String strK = d5q.k(uuid2);
                if (bArr == null || bArr.length == 0) {
                    m(j(this.g, "failed to write response packet with null,status >>" + I(), aVar2, strK, false));
                    return;
                }
                if (uuid == null || uuid2 == null) {
                    m(j(this.g, "failed to write response packet with error service or characteristic,status >>" + I(), aVar2, strK, false));
                    return;
                }
                LSConnectState lSConnectState = LSConnectState.ConnectSuccess;
                LSConnectState lSConnectState2 = this.h;
                if (lSConnectState == lSConnectState2 || LSConnectState.GattConnected == lSConnectState2) {
                    T(o3q.y(bArr), uuid, uuid2, i, i2, uVar, bArr);
                    return;
                }
                m(j(this.g, "failed to add response packet,device is not connected..." + this.h + " ,status >>" + I(), aVar2, strK, false));
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            u9qVar = this;
            th = th;
            throw th;
        }
    }

    public boolean W0(int i, int i2) {
        LSDeviceInfo lSDeviceInfoM = kaq.s().M(this.f);
        int i3 = this.E;
        return lSDeviceInfoM != null ? i3 < i : i3 < i2;
    }

    public String a() {
        return this.g;
    }

    public synchronized void b1(byte[] bArr, UUID uuid, UUID uuid2, int i, int i2, com.lifesense.plugin.ble.a.a.u uVar) throws Throwable {
        u9q u9qVar;
        Throwable th;
        try {
            try {
                com.lifesense.plugin.ble.b.a.a aVar = com.lifesense.plugin.ble.b.a.a.Write_Response;
                if (1 == i) {
                    try {
                        aVar = com.lifesense.plugin.ble.b.a.a.Write_No_Response;
                    } catch (Throwable th2) {
                        th = th2;
                        u9qVar = this;
                        throw th;
                    }
                }
                com.lifesense.plugin.ble.b.a.a aVar2 = aVar;
                String strK = d5q.k(uuid2);
                if (bArr == null || bArr.length == 0) {
                    m(j(this.g, "failed to write response packet with null,status >>" + I(), aVar2, strK, false));
                    return;
                }
                if (uuid == null || uuid2 == null) {
                    m(j(this.g, "failed to write response packet with error service or characteristic,status >>" + I(), aVar2, strK, false));
                    return;
                }
                LSConnectState lSConnectState = LSConnectState.ConnectSuccess;
                LSConnectState lSConnectState2 = this.h;
                if (lSConnectState == lSConnectState2 || LSConnectState.GattConnected == lSConnectState2) {
                    d0(o3q.y(bArr), uuid, uuid2, i, i2, uVar, bArr);
                    return;
                }
                m(j(this.g, "failed to add response packet,device is not connected..." + this.h + " ,status >>" + I(), aVar2, strK, false));
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            u9qVar = this;
            th = th;
            throw th;
        }
    }

    public int c() {
        return this.E;
    }

    public LSUpgradeState d() {
        return this.H;
    }

    @Override // com.oplus.aiunit.vision.saq
    public Queue e() {
        return this.N;
    }

    @Override // com.oplus.aiunit.vision.saq
    public void g(e5q e5qVar) {
        this.J = e5qVar;
    }

    @Override // com.oplus.aiunit.vision.saq
    public LSConnectState h() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.saq
    public LSDeviceInfo l() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void n(BluetoothGatt bluetoothGatt) {
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void o(BluetoothGatt bluetoothGatt, int i, int i2) {
        naq naqVar = this.L;
        if (naqVar != null) {
            naqVar.a(bluetoothGatt, i, i2);
        }
    }

    public void o1() {
        u9q u9qVar;
        String simpleName = getClass().getSimpleName();
        try {
            this.I = true;
            s1();
            if (this.G != null) {
                this.F.removeCallbacks(null);
                u9qVar = this;
                try {
                    u9qVar.m(u9qVar.l(this.g, "clear worker:" + simpleName + "[" + this.v + "]", com.lifesense.plugin.ble.b.a.a.Release_Resources, null, true));
                    u9qVar.G.quitSafely();
                    u9qVar.G = null;
                } catch (Exception unused) {
                    u9qVar.m(u9qVar.l(u9qVar.g, "failed to clear handler,has exception:" + simpleName, com.lifesense.plugin.ble.b.a.a.Release_Resources, null, true));
                }
            }
        } catch (Exception unused2) {
            u9qVar = this;
        }
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void p(BluetoothGatt bluetoothGatt, int i, xaq xaqVar) {
        u9q u9qVar;
        String str;
        com.lifesense.plugin.ble.b.a.a aVar;
        String str2;
        boolean z;
        String str3;
        if (xaqVar == null) {
            str3 = "failed to discover gatt service,gattStatus=" + i + "; obj=" + bluetoothGatt;
            str = this.g;
            aVar = com.lifesense.plugin.ble.b.a.a.Discover_Service;
            str2 = null;
            z = false;
            u9qVar = this;
        } else {
            u9qVar = this;
            if (xaqVar.g()) {
                naq naqVar = u9qVar.L;
                if (naqVar != null) {
                    naqVar.c(xaqVar);
                    return;
                }
                return;
            }
            str = u9qVar.g;
            aVar = com.lifesense.plugin.ble.b.a.a.Discover_Service;
            str2 = null;
            z = false;
            str3 = "failed to discover gatt service,incomplete...";
        }
        u9qVar.m(u9qVar.j(str, str3, aVar, str2, z));
        u9qVar.Q0(LSDisconnectStatus.Cancel);
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void q(BluetoothGatt bluetoothGatt, LSConnectState lSConnectState, int i, int i2) throws InterruptedException {
        u9q u9qVar;
        if (LSConnectState.GattConnected == lSConnectState) {
            try {
                Thread.sleep(1000L);
            } catch (Exception unused) {
            }
            if (K0()) {
                m(i(this.g, "no permission to sent discover service request,devcie is disconnect...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                return;
            }
            u9qVar = this;
            u9qVar.J0();
            u9qVar.H0();
            u9qVar.e = null;
            p6q.p().r(bluetoothGatt, bluetoothGatt.getDevice().getAddress());
        } else {
            u9qVar = this;
            if (LSConnectState.Disconnect == lSConnectState) {
                u9qVar.J0();
            }
        }
        naq naqVar = u9qVar.L;
        if (naqVar != null) {
            naqVar.e(u9qVar.x1(), lSConnectState);
        }
    }

    public synchronized void q1() throws Throwable {
        try {
            try {
                m(j(this.g, "send disconnect request from app now...." + this.k, com.lifesense.plugin.ble.b.a.a.Request_Disconnect, null, true));
                this.j = true;
                if (this.k == null) {
                    this.o = true;
                    this.B = LSDisconnectStatus.Unknown;
                    this.y = com.lifesense.plugin.ble.device.proto.a.FREE;
                    this.x = com.lifesense.plugin.ble.device.a.c.FREE;
                    l5q.p().t(this.k, this.f, true);
                } else {
                    Q0(LSDisconnectStatus.Request);
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public synchronized void r1() throws Throwable {
        l5q l5qVarP;
        BluetoothGatt bluetoothGatt;
        String str;
        try {
            try {
                m(l(this.f, "connection timeout!device=" + this.f + "; obj=" + d5q.d(this.k), com.lifesense.plugin.ble.b.a.a.Connect_Timeout, null, true));
                if (this.k == null) {
                    this.o = true;
                    this.B = LSDisconnectStatus.Unknown;
                    this.y = com.lifesense.plugin.ble.device.proto.a.FREE;
                    this.x = com.lifesense.plugin.ble.device.a.c.FREE;
                    l5qVarP = l5q.p();
                    bluetoothGatt = this.k;
                    str = this.f;
                } else {
                    LSDisconnectStatus lSDisconnectStatus = LSDisconnectStatus.Cancel;
                    if (this.o) {
                        return;
                    }
                    m(k("cancel gatt connection with status =" + lSDisconnectStatus + "; current flow=" + I(), 3));
                    this.o = true;
                    l5qVarP = l5q.p();
                    bluetoothGatt = this.k;
                    str = this.f;
                }
                l5qVarP.t(bluetoothGatt, str, true);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void s(com.lifesense.plugin.ble.a.a.o oVar, UUID uuid, UUID uuid2) {
        if (com.lifesense.plugin.ble.a.a.o.EnableDone == oVar) {
            J0();
        }
        naq naqVar = this.L;
        if (naqVar != null) {
            naqVar.b(oVar, true, uuid, uuid2);
            return;
        }
        m(k("faield to callback characteristic status change >>" + oVar, 1));
    }

    public void s1() {
        try {
            this.I = true;
            Handler handler = this.F;
            if (handler != null) {
                handler.removeCallbacks(this.P);
                this.F.removeCallbacks(this.O);
                this.F.removeCallbacks(this.Q);
            }
        } catch (Exception unused) {
        }
    }

    public e5q t1() {
        return o8q.t().T();
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void u(UUID uuid, UUID uuid2, byte[] bArr, com.lifesense.plugin.ble.a.a.u uVar) {
        naq naqVar = this.L;
        if (naqVar != null) {
            naqVar.g(uuid, uuid2, bArr, uVar);
        }
    }

    public String u1() {
        return kaq.s().U(this.f);
    }

    public String v1() {
        long j = this.p;
        return j <= 0 ? "0" : d5q.p(j);
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void w(LSDisconnectStatus lSDisconnectStatus) {
        Q0(lSDisconnectStatus);
    }

    public TimePeriod w1() {
        long j = this.p;
        return j <= 0 ? TimePeriod.UNKNOWN : d5q.v(j);
    }

    public String x1() {
        String str = this.f;
        if (str == null || str.length() == 0) {
            return null;
        }
        return this.f.replace(":", "").toUpperCase();
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void y(String str) {
        naq naqVar = this.L;
        if (naqVar != null) {
            naqVar.d(str);
        }
    }

    public e5q y1() {
        return this.J;
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void z(UUID uuid, UUID uuid2, byte[] bArr) {
        naq naqVar = this.L;
        if (naqVar != null) {
            naqVar.h(uuid, uuid2, bArr);
        }
    }

    public synchronized com.lifesense.plugin.ble.device.proto.a z1() {
        Queue queue = this.z;
        if (queue == null) {
            this.A = null;
            this.y = null;
            m5q.c(this, "failed to get next protocol message froma queue,is empty...", 1);
            return null;
        }
        queue.remove(this.A);
        v6q v6qVar = (v6q) this.z.peek();
        this.A = v6qVar;
        if (v6qVar == null || v6qVar.a() == null) {
            m5q.c(this, "failed to get next protocol message from queue >> " + this.A, 1);
            return null;
        }
        this.y = this.A.a();
        m5q.c(this, "next step is :" + this.y, 3);
        return this.y;
    }

    @Override // com.oplus.aiunit.vision.saq
    public Handler n() {
        return this.F;
    }
}
