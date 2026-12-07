package com.oplus.wearable.linkservice.transport.gms;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.jq9;
import com.oplus.aiunit.vision.kz0;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nx1;
import com.oplus.aiunit.vision.pbn;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.u9e;
import com.oplus.aiunit.vision.uv9;
import com.oplus.aiunit.vision.wo2;
import com.oplus.aiunit.vision.wz3;
import com.oplus.aiunit.vision.ysn;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.transport.gms.c;
import com.oplus.wearable.linkservice.transport.gms.d;
import com.oplus.wearable.linkservice.transport.gms.e;
import com.oplus.wearable.linkservice.transport.gms.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class b implements d.a, d.c, uv9, e.a, nx1.d, nx1.b {
    public String i;
    public final ExecutorService j;
    public c.f k;
    public c.e l;
    public ModuleInfo m;
    public Context n;
    public boolean p;
    public Handler o = new Handler(Looper.getMainLooper());
    public f q = null;

    public class a implements jq9.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.jq9.a
        public void a(int i) {
            r6p.b(b.this.i, "consult onFailed: " + i);
            b.this.B();
        }

        @Override // com.oplus.aiunit.vision.jq9.a
        public void b(ModuleInfo moduleInfo, ysn ysnVar) {
            r6p.a(b.this.i, "onSuccess: moduleInfo " + moduleInfo + ",transferConfig " + ysnVar);
            b.this.A();
        }
    }

    public b(@NonNull Context context, ModuleInfo moduleInfo) {
        this.i = "BrW";
        this.n = context;
        this.m = moduleInfo;
        String macAddress = moduleInfo.getMacAddress();
        this.i += ":" + (macAddress != null ? macAddress.substring(macAddress.length() - 5) : macAddress);
        String str = this.i + "#" + Integer.toHexString(hashCode());
        this.i = str;
        this.j = iw8.e(str);
        r6p.d(this.i, "BrConnectionWrapper: " + moduleInfo);
    }

    public final void A() {
        this.m.setState(2);
        this.l.b(this.m, 5);
        this.o.removeCallbacksAndMessages(null);
    }

    public final void B() {
        this.m.setState(3);
        c.e eVar = this.l;
        if (eVar != null) {
            eVar.a(this.m, 5);
        }
        this.o.removeCallbacksAndMessages(null);
        this.q.h();
        wz3.f().l(this.m);
    }

    public void C() {
        this.o.removeCallbacksAndMessages(null);
    }

    public final synchronized void D(final boolean z) {
        if (this.j.isShutdown()) {
            r6p.b(this.i, "reconnectByNodeId ExecutorService isShutdown");
            return;
        }
        final String strG = e.d().g(this.m.getNodeId());
        this.j.submit(new Runnable() { // from class: com.oplus.aiunit.vision.lz1
            @Override // java.lang.Runnable
            public final void run() {
                this.i.y(strG, z);
            }
        });
    }

    public void E(@NonNull c.f fVar) {
        this.k = fVar;
    }

    public synchronized void F() {
        r6p.d(this.i, "release:");
        if (this.n == null) {
            return;
        }
        this.j.shutdown();
        this.q.g();
        nx1.i().o(this);
        nx1.i().m(this);
    }

    public final void G() {
        r6p.a(this.i, "removeGMSListener:");
        String strG = e.d().g(this.m.getNodeId());
        r6p.a(this.i, "removeGMSListener: nodeId:" + strG);
        d.f().i(this);
        d.f().k(strG);
        e.d().l(this);
    }

    public void H(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) throws InterruptedException {
        r6p.d(this.i, "sendData: moduleInfo:" + moduleInfo);
        this.q.i(moduleInfo, kz0Var, 2);
    }

    public boolean I(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
        r6p.d(this.i, "sendMessage:");
        return this.q.i(moduleInfo, kz0Var, 1);
    }

    public final void J(final String str, String str2, ModuleInfo moduleInfo, kz0 kz0Var) throws IllegalArgumentException {
        String nodeId = moduleInfo.getNodeId();
        String strG = e.d().g(nodeId);
        if (!TextUtils.isEmpty(strG)) {
            byte[] bArrC = kz0Var.c();
            final wo2<Void> wo2VarB = kz0Var.b();
            r6p.i(str, strG + " W -->", bArrC);
            Wearable.getMessageClient(this.n).sendMessage(strG, str2, bArrC).b(new lfd() { // from class: com.oplus.aiunit.vision.qz1
                @Override // com.oplus.aiunit.vision.lfd
                public final void onComplete(nkm nkmVar) {
                    this.a.z(str, wo2VarB, nkmVar);
                }
            });
            return;
        }
        if (kz0Var.b() != null) {
            kz0Var.b().a(new Throwable("did not find nodeId for mac: " + d7b.a(nodeId)), -1);
        }
        r6p.b(this.i, "did not find nodeId for mac: " + d7b.a(nodeId));
    }

    public void K(ModuleInfo moduleInfo) {
        this.m = moduleInfo;
    }

    public final void L() {
        jq9 jq9VarG = wz3.f().g(this.m);
        if (jq9VarG == null) {
            B();
        } else {
            jq9VarG.f(new a());
        }
    }

    public void M() {
        this.l = null;
    }

    public void N() {
        this.k = null;
    }

    @Override // com.oplus.aiunit.vision.nx1.d
    public void a(BluetoothDevice bluetoothDevice, int i, int i2) {
        if (bluetoothDevice == null) {
            return;
        }
        if (TextUtils.equals(this.m.getMacAddress(), bluetoothDevice.getAddress())) {
            if (i == 0) {
                r6p.a(this.i, "onDeviceConnectionStatusChanged: disconnect");
                B();
            } else if (i == 2) {
                r6p.a(this.i, "onDeviceConnectionStatusChanged: connect");
            }
        }
    }

    @Override // com.oplus.aiunit.vision.uv9
    public boolean b() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.uv9
    public boolean c() {
        if (BluetoothAdapter.getDefaultAdapter().isEnabled()) {
            return this.p;
        }
        r6p.a(this.i, "isNeedRetry: bluetooth not enable ");
        return false;
    }

    @Override // com.oplus.aiunit.vision.nx1.b
    public void d(int i) {
        if (i == 10 || i == 13) {
            r6p.a(this.i, "onBluetoothStateChanged: disconnect " + i);
            B();
        }
    }

    @Override // com.oplus.wearable.linkservice.transport.gms.e.a
    public void e(String str, String str2, String str3) {
        if (TextUtils.equals(str, this.m.getNodeId())) {
            d.f().k(str3);
            d.f().c(str2, this);
        }
    }

    @Override // com.oplus.wearable.linkservice.transport.gms.d.a
    public void onCapabilityChanged(@NonNull CapabilityInfo capabilityInfo) {
        r6p.d(this.i, "onCapabilityChanged: capabilityInfo:" + capabilityInfo);
        if (!TextUtils.equals("heytap/watch/capability", capabilityInfo.getName())) {
            r6p.d(this.i, "onCapabilityChanged:" + capabilityInfo);
            return;
        }
        Set<Node> nodes = capabilityInfo.getNodes();
        if (nodes == null || nodes.size() == 0) {
            r6p.d(this.i, "onCapabilityChanged: Node List is NULL");
            B();
            return;
        }
        boolean z = false;
        for (Node node : nodes) {
            r6p.d(this.i, "onCapabilityChanged: Node:" + node);
            if (TextUtils.equals(node.getId(), e.d().g(this.m.getNodeId())) && node.isNearby()) {
                z = true;
            }
        }
        if (!z) {
            B();
        } else if (this.p) {
            L();
        } else {
            r6p.d(this.i, "onCapabilityChanged: not need reconnect");
        }
    }

    @Override // com.oplus.wearable.linkservice.transport.gms.d.c
    public void onMessageReceived(@NonNull MessageEvent messageEvent) throws IllegalArgumentException {
        String str;
        r6p.a(this.i, "onMessageReceived:" + messageEvent);
        if (this.k == null || this.m == null) {
            r6p.b(this.i, "onMessageReceived: mDataReceivedCallback or mModuleInfo is null");
            return;
        }
        String sourceNodeId = messageEvent.getSourceNodeId();
        String path = messageEvent.getPath();
        byte[] data = messageEvent.getData();
        kz0 kz0Var = new kz0(data);
        if (TextUtils.equals(path, "/heytap/watch/message")) {
            str = "cmd";
        } else if (!TextUtils.equals(path, "/heytap/watch/data")) {
            return;
        } else {
            str = "data";
        }
        r6p.i(str, sourceNodeId + " R -->", data);
        if (wz3.f().b(this.m, kz0Var)) {
            return;
        }
        if (TextUtils.equals(path, "/heytap/watch/message")) {
            this.k.a(this.m, kz0Var);
            return;
        }
        if (TextUtils.equals(path, "/heytap/watch/data")) {
            this.k.b(this.m, kz0Var);
            return;
        }
        r6p.a(this.i, "onMessageReceived: path" + path + " path is invalid");
    }

    public final void p() {
        r6p.a(this.i, "addGMSListener:");
        String strG = e.d().g(this.m.getNodeId());
        r6p.a(this.i, "addGMSListener nodeId:" + strG);
        d.f().a(this);
        d.f().c(strG, this);
        e.d().c(this);
    }

    public synchronized void q(boolean z) {
        if (this.j.isShutdown()) {
            r6p.b(this.i, "connect ExecutorService isShutdown");
            return;
        }
        p();
        this.p = z;
        this.j.submit(new Runnable() { // from class: com.oplus.aiunit.vision.mz1
            @Override // java.lang.Runnable
            public final void run() {
                this.i.u();
            }
        });
        this.m.setState(1);
        this.o.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.nz1
            @Override // java.lang.Runnable
            public final void run() {
                this.i.v();
            }
        }, TimeUnit.SECONDS.toMillis(10L));
    }

    public void r() {
        r6p.k(this.i, "disconnect: ");
        G();
        B();
    }

    public void registerConnectionChangedListener(@NonNull c.e eVar) {
        this.l = eVar;
    }

    @Override // com.oplus.aiunit.vision.uv9
    public void retry() {
        r6p.d(this.i, "retry: try to reconnect");
        D(true);
    }

    public final List<String> s() {
        r6p.d(this.i, "getConnectedNodes:");
        ArrayList arrayList = new ArrayList();
        try {
            for (Node node : (List) mmm.a(Wearable.getNodeClient(this.n).getConnectedNodes())) {
                arrayList.add(node.getId());
                r6p.d(this.i, "getConnectedNodes node:" + node);
            }
        } catch (InterruptedException | ExecutionException e) {
            r6p.b(this.i, "Task failed: " + e);
        }
        return arrayList;
    }

    public void t() {
        r6p.a(this.i, "init:");
        f fVar = new f(50, 50L, new f.b() { // from class: com.oplus.aiunit.vision.kz1
            @Override // com.oplus.wearable.linkservice.transport.gms.f.b
            public final void a(ModuleInfo moduleInfo, kz0 kz0Var, int i) throws IllegalArgumentException {
                this.a.w(moduleInfo, kz0Var, i);
            }
        });
        this.q = fVar;
        fVar.d();
        nx1.i().f(this);
        nx1.i().d(this);
    }

    public String toString() {
        return "BrConnectionWrapper{mModuleInfo=" + this.m + AbstractJsonLexerKt.END_OBJ;
    }

    public final /* synthetic */ void u() {
        List<String> listS = s();
        if (listS.contains(e.d().g(this.m.getNodeId()))) {
            L();
            return;
        }
        for (final String str : listS) {
            pbn.b(new Runnable() { // from class: com.oplus.aiunit.vision.pz1
                @Override // java.lang.Runnable
                public final void run() {
                    com.oplus.wearable.linkservice.transport.gms.e.d().m(str);
                }
            });
        }
        D(false);
    }

    public final /* synthetic */ void v() {
        r6p.k(this.i, "connect: time out");
        this.m.setState(3);
        B();
    }

    public final /* synthetic */ void w(ModuleInfo moduleInfo, kz0 kz0Var, int i) throws IllegalArgumentException {
        if (i == 1) {
            J("cmd", "/heytap/phone/message", moduleInfo, kz0Var);
        } else if (i == 2) {
            J("data", "/heytap/phone/data", moduleInfo, kz0Var);
        }
    }

    public final /* synthetic */ void x() {
        r6p.k(this.i, "connect: time out");
        this.m.setState(3);
        B();
    }

    public final /* synthetic */ void y(String str, boolean z) {
        boolean zD;
        if (str != null) {
            try {
                zD = u9e.d(this.n, str);
            } catch (Exception unused) {
            }
        } else {
            zD = false;
        }
        if (!zD) {
            r6p.k(this.i, "retry: call reconnectByNodeId failed ");
        }
        if (z) {
            q(this.p);
        } else {
            this.o.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.oz1
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.x();
                }
            }, TimeUnit.SECONDS.toMillis(10L));
        }
    }

    public final /* synthetic */ void z(String str, wo2 wo2Var, nkm nkmVar) {
        if (nkmVar.p()) {
            r6p.d(this.i, str + " [sendMessage -> onSuccess]");
            if (wo2Var != null) {
                wo2Var.onSuccess(null);
                return;
            }
            return;
        }
        Exception excK = nkmVar.k();
        String message = excK == null ? AbstractJsonLexerKt.NULL : excK.getMessage();
        r6p.d(this.i, str + " [sendMessage -> onFailure] " + message);
        if (wo2Var != null) {
            wo2Var.a(excK, -1);
        }
    }
}
