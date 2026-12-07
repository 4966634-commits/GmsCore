package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.protobuf.ByteString;
import com.heytap.accessory.accessorymanager.AccessoryManager;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.pair.PairManager;
import com.heytap.accessory.utils.HexUtils;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.protocol.dm.DMProto$NotifyDisconnectResponse;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wearable.oaf.proto.OafRecorder$NodeRecode;
import com.oplus.aiunit.vision.fad;
import com.oplus.aiunit.vision.mx1;
import com.oplus.aiunit.vision.u9d;
import com.oplus.aiunit.vision.xv9;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.b;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes10.dex */
public class w9d implements fad.a, u9d.c, b.a {
    public final boolean A;
    public boolean C;
    public final String i;
    public final String j;
    public final fad k;
    public final fad l;
    public mx1 m;
    public u9d n;
    public x9d o;
    public boolean p;
    public final OafRecorder$NodeRecode.Builder s;
    public int t;
    public final xe5 v;
    public boolean w;
    public final tlf z;
    public volatile Node q = null;
    public volatile int r = 0;
    public String u = "";
    public boolean x = false;
    public int y = 4;
    public final Handler B = new a(jdc.a());
    public boolean D = false;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i == 1) {
                r6p.d(w9d.this.i, "timeout wait client dis rsp, dis initiative");
                w9d.this.w = false;
                w9d.this.y();
            } else if (i == 2) {
                r6p.d(w9d.this.i, "reCreateBond: ");
                w9d.this.z.onReCreateBond(w9d.this.j, w9d.this.F());
            }
        }
    }

    public class b implements uv9 {
        public final /* synthetic */ String i;

        public b(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.uv9
        public boolean b() {
            int bondState = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(w9d.this.j).getBondState();
            boolean z = bondState == 12;
            if (!z) {
                r6p.k(w9d.this.i, "retry device not bond " + bondState);
            }
            return z;
        }

        @Override // com.oplus.aiunit.vision.uv9
        public boolean c() {
            if (BluetoothAdapter.getDefaultAdapter().isEnabled()) {
                return w9d.this.w;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.uv9
        public void retry() throws PackageManager.NameNotFoundException {
            e9d.a.u(this.i, "Auto retry");
            w9d.this.w();
        }
    }

    public class c implements xv9.a {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.xv9.a
        public void a(rp5 rp5Var, int i) {
            if (e9d.a.V()) {
                w9d.this.v.start();
            } else {
                w9d.this.v.stop();
            }
        }

        @Override // com.oplus.aiunit.vision.xv9.a
        public void b(rp5 rp5Var) {
            w9d.this.v.stop();
        }
    }

    public class d implements mx1.b {
        public final /* synthetic */ Context a;
        public final /* synthetic */ int b;

        public d(Context context, int i) {
            this.a = context;
            this.b = i;
        }

        @Override // com.oplus.aiunit.vision.mx1.b
        public boolean connect() {
            r6p.d(w9d.this.i, "connect:");
            PairManager.getInstance(this.a).startBond(w9d.this.j, this.b);
            return true;
        }

        @Override // com.oplus.aiunit.vision.mx1.b
        public void disconnect() {
            r6p.d(w9d.this.i, "disconnect:");
            PairManager.getInstance(this.a).cancelBond(w9d.this.j);
        }
    }

    public w9d(String str, OafRecorder$NodeRecode.Builder builder, tlf tlfVar) {
        this.j = str;
        this.s = builder;
        this.z = tlfVar;
        String str2 = str.substring(str.length() - 5) + "'" + sf8.a();
        this.i = "OafDevice:" + str2;
        String str3 = "OafNode:" + str2 + ":";
        int connectionType = builder.getConnectionType();
        int iD = hx3.d(connectionType);
        this.k = new fad(str3 + "M", str, iD, 0, false, this);
        boolean zE = hx3.e(connectionType);
        this.A = zE;
        this.l = new fad(str3 + "S", str, iD, 1, zE, this);
        xe5 xe5Var = new xe5("OAF:" + str2, 0, true, str);
        this.v = xe5Var;
        xe5Var.c(new b(str));
        xe5Var.setOnConnectChangeHoldListener(new c());
    }

    public void A() {
        r6p.d(this.i, "disconnectAsUnderlayerReport:");
        y();
    }

    public void B() {
        r6p.d(this.i, "forgetDevice:");
        this.w = false;
        this.k.r();
        this.l.r();
        this.n.o(this);
        this.o.b(this.j);
        com.heytap.health.adaptersdk.a.i().q(this);
        mx1 mx1Var = this.m;
        if (mx1Var != null) {
            mx1Var.n();
        }
        hp2.m().y(this.j, V(false, false), "forgetDev", t74.a(H()));
    }

    public String C() {
        return this.j;
    }

    public Map<String, ServiceProfile> D() {
        HashMap map = new HashMap(this.k.g());
        map.putAll(this.l.g());
        return map;
    }

    public byte[] E() {
        return this.s.getRemoteDeviceId().toByteArray();
    }

    public synchronized Node F() {
        try {
            if (this.q == null) {
                r6p.k(this.i, "getLastNode: mLastNode==null");
                V(false, false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.q;
    }

    public OafRecorder$NodeRecode.Builder G() {
        return this.s;
    }

    public int H() {
        if (this.A) {
            return this.l.h();
        }
        return 1;
    }

    public void I(u9d u9dVar, x9d x9dVar) {
        r6p.d(this.i, "init:");
        this.n = u9dVar;
        u9dVar.d(this);
        this.o = x9dVar;
        com.heytap.health.adaptersdk.a.i().g(this);
    }

    public boolean J() {
        return this.r == 3;
    }

    public boolean K() {
        mx1 mx1Var = this.m;
        if (mx1Var != null) {
            return mx1Var.l();
        }
        return false;
    }

    public void L() {
        this.o.b(this.j);
        Node nodeF = F();
        nodeF.putErrorCode(-1011);
        nodeF.putErrorMsg("K-1011");
        hp2.m().y(this.j, nodeF, "kscPairFailed", 1);
    }

    public final /* synthetic */ void M() {
        qv7.a.b(this.j, this.s.getConnectionType());
    }

    public boolean N() {
        if (!this.A) {
            r6p.d(this.i, "needConnectMain: not need get runMode");
            return false;
        }
        int iH = H();
        boolean zA = y8h.a(iH);
        boolean zB = y8h.b(iH);
        r6p.d(this.i, "needConnectMain: runMode=" + iH + " highPerformance=" + zA + " mix=" + zB);
        return zA || zB;
    }

    public void O(fad fadVar, int i) {
        fadVar.p(i);
        fadVar.w(null);
        this.r = 0;
    }

    public final void P() {
        xe5 xe5Var;
        if (!BluetoothAdapter.getDefaultAdapter().isEnabled()) {
            r6p.d(this.i, "onOafNodeDisconnect: bluetooth no Enabled");
            xe5 xe5Var2 = this.v;
            if (xe5Var2 != null) {
                xe5Var2.stop();
                return;
            }
            return;
        }
        if (!e9d.a.V()) {
            this.v.stop();
            return;
        }
        if (!this.w || (xe5Var = this.v) == null) {
            return;
        }
        if (this.x) {
            r6p.d(this.i, "onOafNodeDisconnect: refresh retry");
            this.v.stop();
            this.v.start();
            this.x = false;
            return;
        }
        if (xe5Var.g()) {
            this.v.a(null, -1);
        } else {
            r6p.d(this.i, "onOafNodeDisconnect: start retry");
            this.v.start();
        }
    }

    public boolean Q() {
        return this.D;
    }

    public synchronized void R(String str) {
        byte[] bArrHexStrToByteArray = HexUtils.hexStrToByteArray(str);
        if (bArrHexStrToByteArray == null) {
            r6p.k(this.i, "setOafModelId: oafModelId is null " + str);
            return;
        }
        if (Arrays.equals(this.s.getOafModelId().toByteArray(), bArrHexStrToByteArray)) {
            return;
        }
        r6p.d(this.i, "setOafModelId: oafModelId=" + str + Consistents.SPLIT_DOS + HexUtils.byteArrayToHexStr(bArrHexStrToByteArray));
        this.s.setOafModelId(ByteString.copyFrom(bArrHexStrToByteArray));
        this.o.d(this, true);
        if (bArrHexStrToByteArray.length > 0) {
            r6p.d(this.i, "connect: " + HexUtils.byteArrayToHexStr(bArrHexStrToByteArray));
            byte[] byteArray = this.s.getLocalDeviceId().toByteArray();
            if (byteArray == null || byteArray.length == 0) {
                try {
                    byteArray = this.n.f().getLocalDeviceId();
                } catch (IOException unused) {
                }
            }
            t13.a().b(byteArray, this.s.getRemoteDeviceId().toByteArray(), bArrHexStrToByteArray);
        }
    }

    public void S(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr != null) {
            this.s.setLocalDeviceId(ByteString.copyFrom(bArr));
        } else {
            r6p.b(this.i, "setParam localDeviceId null");
        }
        if (bArr2 != null) {
            this.s.setRemoteDeviceId(ByteString.copyFrom(bArr2));
        } else {
            r6p.b(this.i, "setParam remoteDeviceId null");
        }
        if (bArr3 != null) {
            this.s.setKscAlias(ByteString.copyFrom(bArr3));
        } else {
            r6p.b(this.i, "setParam kscAlias null");
        }
        if (bArr4 != null) {
            this.s.setKsc(ByteString.copyFrom(bArr4));
        } else {
            r6p.b(this.i, "setParam ksc null");
        }
        this.o.d(this, true);
    }

    public void T(boolean z) {
        this.D = z;
    }

    public void U(PrintWriter printWriter, boolean z) {
        this.C = z;
        printWriter.println("address=" + this.j);
        this.v.j(printWriter, z);
    }

    public synchronized Node V(boolean z, boolean z2) {
        if (hx3.f(this.s.getConnectionType())) {
            z2 = true;
        }
        boolean z3 = z2;
        this.q = bcd.c(this.j, this.u, this.s.getConnectionType(), this.s.getNodeId(), z, z3);
        this.q.setWearOSId(this.s.getWearosId());
        r6p.d(this.i, "updateNode: connected=" + z + " main=" + z3 + " set mLastNode= " + Integer.toHexString(this.q.hashCode()));
        return this.q;
    }

    @Override // com.oplus.aiunit.vision.u9d.c
    @SuppressLint({"MissingPermission"})
    public void a(PeerAccessory peerAccessory) {
        if (TextUtils.equals(peerAccessory.getAddress(), this.j)) {
            this.y = 4;
            AccessoryManager accessoryManagerF = this.n.f();
            int transportType = peerAccessory.getTransportType();
            int uUIDType = peerAccessory.getUUIDType();
            if (!TextUtils.isEmpty(peerAccessory.getName())) {
                this.u = peerAccessory.getName();
            } else if (TextUtils.isEmpty(this.u)) {
                this.u = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(this.j).getName();
            }
            r6p.d(this.i, "onAccessoryConnect: transportType=" + transportType + " uuidType=" + uUIDType);
            if (transportType == this.k.i() && uUIDType == this.k.j()) {
                this.k.w(accessoryManagerF.getAvailableServices(peerAccessory.getId()));
                this.k.o(!this.p);
                this.r = 3;
                return;
            }
            if (transportType == this.l.i() && uUIDType == this.l.j()) {
                this.l.w(accessoryManagerF.getAvailableServices(peerAccessory.getId()));
                this.l.o(true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fad.a
    public void b(fad fadVar, boolean z, int i) {
        r6p.a(this.i, "onOafNodeDisconnect: preConnected=" + z + " " + this.x);
        if (fadVar == this.l) {
            this.r = 0;
            Node nodeV = V(false, false);
            nodeV.putErrorCode(i);
            nodeV.putErrorMsg("B" + i);
            hp2.m().y(this.j, nodeV, "McuDis", t74.a(H()));
            P();
            return;
        }
        if (fadVar == this.k && N()) {
            Node nodeV2 = V(false, false);
            nodeV2.putErrorCode(i);
            nodeV2.putErrorMsg(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS + i);
            this.r = 0;
            hp2.m().y(this.j, nodeV2, "ApDis", t74.a(H()));
            P();
        }
    }

    @Override // com.oplus.aiunit.vision.fad.a
    public void c(fad fadVar, DMProto$NotifyDisconnectResponse dMProto$NotifyDisconnectResponse) {
        if (!this.B.hasMessages(1)) {
            r6p.k(this.i, "onNotifyDisconnectResponse: ignore this event, cause not request disconnect");
            return;
        }
        r6p.d(this.i, "onNotifyDisconnectResponse: do disconnect");
        this.B.removeMessages(1);
        this.w = false;
        y();
    }

    @Override // com.oplus.aiunit.vision.u9d.c
    public void d(PeerAccessory peerAccessory) {
        if (TextUtils.equals(peerAccessory.getAddress(), this.j)) {
            if (this.y <= 0) {
                r6p.k(this.i, "onAccessoryKscError: retried failed again");
                s1b.c(jf8.a(), this.i, "KSC 重试失败");
                hp2.m().y(this.j, F(), "kscRetryFailed", t74.a(H()));
            } else {
                r6p.d(this.i, "onAccessoryKscError: remain " + this.y);
                this.B.sendEmptyMessageDelayed(2, 200L);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.u9d.c
    @SuppressLint({"MissingPermission"})
    public void e(PeerAccessory peerAccessory, int i) {
        if (TextUtils.equals(peerAccessory.getAddress(), this.j)) {
            if (!TextUtils.isEmpty(peerAccessory.getName())) {
                this.u = peerAccessory.getName();
            } else if (TextUtils.isEmpty(this.u)) {
                this.u = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(this.j).getName();
            }
            int transportType = peerAccessory.getTransportType();
            int uUIDType = peerAccessory.getUUIDType();
            r6p.d(this.i, "onAccessoryDisconnect: transportType=" + transportType + " uuidType=" + uUIDType);
            fad fadVar = null;
            if (transportType == this.k.i() && uUIDType == this.k.j()) {
                fad fadVar2 = this.k;
                fadVar2.p(i);
                this.k.w(null);
                this.r = 0;
                fadVar = fadVar2;
            } else if (transportType == this.l.i() && uUIDType == this.l.j()) {
                fadVar = this.l;
            }
            if (fadVar != null) {
                O(fadVar, i);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w9d) {
            return Objects.equals(this.j, ((w9d) obj).j);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fad.a
    public void f(fad fadVar) {
        r6p.d(this.i, "onOafNodeConnect: " + fadVar.j());
        if (fadVar != this.l) {
            if (fadVar != this.k) {
                r6p.b(this.i, "onOafNodeConnect: unknown oafNode " + fadVar);
                return;
            }
            this.w = true;
            r6p.d(this.i, "onOafNodeConnect: main connected");
            Node nodeV = V(true, true);
            this.r = 3;
            xe5 xe5Var = this.v;
            int iF = xe5Var != null ? xe5Var.f() : 0;
            e9d.a.x();
            hp2.m().v(this.j, nodeV, t74.a(H()), iF, "ApConn");
            xe5 xe5Var2 = this.v;
            if (xe5Var2 != null) {
                xe5Var2.b(null);
            }
            if (this.p) {
                this.o.c(this);
                return;
            }
            return;
        }
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.v9d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.M();
            }
        });
        boolean zN = N();
        r6p.d(this.i, "onOafNodeConnect: sub connected needConnectMain=" + zN);
        if (zN) {
            e9d.a.r();
            this.k.d(this.n, this.t, this.s.getConnectionType());
            return;
        }
        this.w = true;
        Node nodeV2 = V(true, false);
        this.r = 3;
        xe5 xe5Var3 = this.v;
        int iF2 = xe5Var3 != null ? xe5Var3.f() : 0;
        e9d.a.x();
        hp2.m().v(this.j, nodeV2, t74.a(H()), iF2, "McuConn");
        xe5 xe5Var4 = this.v;
        if (xe5Var4 != null) {
            xe5Var4.b(null);
        }
        if (this.p) {
            this.o.c(this);
        }
    }

    @Override // com.oplus.aiunit.vision.u9d.c
    public void g(@NonNull List<PeerAccessory> list) {
        boolean z = false;
        boolean z2 = false;
        for (PeerAccessory peerAccessory : list) {
            if (TextUtils.equals(peerAccessory.getAddress(), this.j)) {
                if (peerAccessory.getUUIDType() == this.l.j()) {
                    z2 = true;
                } else if (peerAccessory.getUUIDType() == this.k.j()) {
                    z = true;
                }
            }
        }
        int iH = H();
        r6p.d(this.i, "onAccessoryCrash: lastMain=" + z + " lastSub=" + z2 + " runMode=" + iH + " status=" + this.r);
        if (z2) {
            O(this.l, 20001);
        } else {
            if (z) {
                return;
            }
            if (y8h.a(iH) || y8h.b(iH)) {
                O(this.k, 20001);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fad.a
    public void h(fad fadVar, int i, int i2) {
        r6p.d(this.i, "onRunModeChanged: preMode=" + i + " runMode=" + i2 + " mStatus=" + this.r);
        if (J()) {
            hp2.m().I(this.j, F(), i, i2);
        }
    }

    public int hashCode() {
        return Objects.hashCode(this.j);
    }

    @Override // com.oplus.wearable.linkservice.sdk.b.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        if (TextUtils.equals(str, this.j)) {
            this.l.q(str, messageEvent);
        }
    }

    public void r(String str) {
        this.s.setWearosId(str);
        this.o.d(this, true);
    }

    public final boolean s(String str) {
        BluetoothDevice remoteDevice = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(str);
        try {
            return ((Boolean) remoteDevice.getClass().getDeclaredMethod("cancelBondProcess", null).invoke(remoteDevice, null)).booleanValue();
        } catch (Exception e) {
            r6p.k(this.i, "cancelBondProcess failed " + e);
            return false;
        }
    }

    public void t(boolean z, boolean z2) throws PackageManager.NameNotFoundException {
        u(z, z2, true);
    }

    public void u(boolean z, boolean z2, boolean z3) throws PackageManager.NameNotFoundException {
        boolean z4;
        xe5 xe5Var;
        this.w = z2;
        this.x = z3;
        if (z3 && (xe5Var = this.v) != null) {
            xe5Var.stop();
        }
        byte[] byteArray = this.s.getLocalDeviceId().toByteArray();
        byte[] byteArray2 = this.s.getRemoteDeviceId().toByteArray();
        byte[] byteArray3 = this.s.getKscAlias().toByteArray();
        byte[] byteArray4 = this.s.getKsc().toByteArray();
        boolean z5 = true;
        if (byteArray2 == null || byteArray2.length == 0) {
            r6p.b(this.i, "mLocalDeviceId is null");
            z4 = true;
        } else {
            z4 = false;
        }
        if (byteArray3 == null || byteArray3.length == 0) {
            r6p.b(this.i, "kscAlias is null");
            z4 = true;
        }
        if (byteArray4 == null || byteArray4.length == 0) {
            r6p.b(this.i, "mKsc is null");
        } else {
            z5 = z4;
        }
        if (z5 || z) {
            this.y = 4;
            r6p.d(this.i, "connect: reset ksc retry");
        }
        if (z5) {
            this.z.onReCreateBond(this.j, F());
            return;
        }
        this.k.v(byteArray, byteArray2, byteArray3, byteArray4);
        this.l.v(byteArray, byteArray2, byteArray3, byteArray4);
        this.p = z;
        this.t = 0;
        w();
    }

    public void v(boolean z, boolean z2, boolean z3, String str) throws PackageManager.NameNotFoundException {
        if (!this.w) {
            r6p.d(this.i, "connectCheckExpect: out not expect connect, ignore");
            return;
        }
        if (z3 && this.C) {
            r6p.d(this.i, "connectCheckExpect: Shield connect ignore");
        } else if (J()) {
            r6p.d(this.i, "connected, ignore");
        } else {
            e9d.a.u(this.j, str);
            u(z, this.w, z2);
        }
    }

    public final void w() throws PackageManager.NameNotFoundException {
        e9d.a.Q();
        if (this.B.hasMessages(1)) {
            r6p.d(this.i, "connectInner: remove disconnect timeout");
        }
        this.B.removeMessages(1);
        byte[] byteArray = this.s.getOafModelId().toByteArray();
        if (byteArray != null && byteArray.length > 0) {
            r6p.d(this.i, "connect: " + HexUtils.byteArrayToHexStr(byteArray));
            byte[] byteArray2 = this.s.getLocalDeviceId().toByteArray();
            if (byteArray2 == null || byteArray2.length == 0) {
                try {
                    byteArray2 = this.n.f().getLocalDeviceId();
                } catch (IOException unused) {
                }
            }
            t13.a().b(byteArray2, this.s.getRemoteDeviceId().toByteArray(), byteArray);
        }
        if (this.r != 2) {
            this.l.d(this.n, this.t, this.s.getConnectionType());
            return;
        }
        r6p.k(this.i, "connect: " + this.r + " ignore");
    }

    public synchronized void x(Context context, boolean z, int i) {
        try {
            if (this.m == null) {
                this.m = new mx1(this.j, z, new d(context, i));
            }
            this.y--;
            this.m.i();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void y() {
        xe5 xe5Var;
        AccessoryManager accessoryManagerF = this.n.f();
        this.r = 1;
        if (!this.w && (xe5Var = this.v) != null) {
            xe5Var.stop();
        }
        this.l.f(accessoryManagerF);
        this.k.f(accessoryManagerF);
        mx1 mx1Var = this.m;
        if (mx1Var != null) {
            mx1Var.n();
        }
    }

    public void z(Context context, boolean z) {
        this.w = false;
        boolean zCancelBond = PairManager.getInstance(context).cancelBond(this.j);
        mx1 mx1Var = this.m;
        if (mx1Var != null) {
            mx1Var.j();
        }
        xe5 xe5Var = this.v;
        if (xe5Var != null) {
            xe5Var.stop();
        }
        boolean zJ = J();
        if (!zJ) {
            z = true;
        }
        this.B.removeMessages(2);
        if (!z) {
            this.B.removeMessages(1);
            this.B.sendEmptyMessageDelayed(1, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            this.k.t("dis req timeout=2000ms");
            return;
        }
        r6p.d(this.i, "disconnect: direct conn=" + zJ);
        y();
        if (zCancelBond) {
            boolean zS = s(this.j);
            r6p.d(this.i, "disconnect: cancelBondProcess=" + zS);
            hp2.m().y(this.j, V(false, false), "CancelPair", t74.a(H()));
        }
    }
}
