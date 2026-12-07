package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.jjc;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.un4;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes8.dex */
public class gz0 implements jp4.a, un4.a, up4.a {
    public final ExecutorService i;
    public final LinkedBlockingQueue<jp2> j;
    public final Map<String, LinkedList<c>> k;
    public final Map<String, c0i> l;
    public final List<jrf> m;
    public final CopyOnWriteArrayList<up4.a> n;
    public final Handler o;
    public b p;

    public static class a {
        public static gz0 a = new gz0();
    }

    public class b extends Thread {
        public volatile boolean i;

        public void a() {
            this.i = false;
            interrupt();
        }

        public boolean b() {
            return this.i && isAlive();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.i) {
                try {
                    gz0.this.N((jp2) gz0.this.j.take());
                } catch (InterruptedException e) {
                    f2b.g("BTClient", "run: ex " + e);
                    return;
                }
            }
        }

        public b() {
            this.i = true;
        }
    }

    public static class c implements Runnable {
        public final jp2 i;
        public final List<c> j;

        public c(@NonNull jp2 jp2Var, List<c> list) {
            this.i = jp2Var;
            this.j = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.j) {
                this.j.remove(this);
                f2b.c("BTClient", "On wait response msg timeout, send msg:" + this.i.a);
                jp2 jp2Var = this.i;
                jp2Var.b.e(new jjc.a(3, jp2Var.a, null));
            }
        }
    }

    public static /* synthetic */ void f(jp2 jp2Var, MessageEvent messageEvent, String str) {
        jjc.a aVar = new jjc.a(1, jp2Var.a, messageEvent);
        aVar.g(str);
        jp2Var.b.e(aVar);
    }

    public static /* synthetic */ void g(String str) {
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(str);
        if (boundDeviceInfoByMac != null) {
            ip4Var.disconnectDeviceByMac(new DMPairParams(boundDeviceInfoByMac.getMac(), boundDeviceInfoByMac.getModel(), "btclient dis"));
        }
    }

    public static gz0 s() {
        return a.a;
    }

    public static String t(Node node) {
        Module mainModule = node.getMainModule();
        if (mainModule != null && mainModule.getState() == 2) {
            return mainModule.getMacAddress();
        }
        Module stubModule = node.getStubModule();
        if (stubModule == null || stubModule.getState() != 2) {
            return null;
        }
        return stubModule.getMacAddress();
    }

    public final String A(@NonNull jp2 jp2Var) {
        return String.valueOf(jp2Var.a.getServiceId()) + jp2Var.a.getCommandId();
    }

    public final void B(@NonNull final jp2 jp2Var) {
        if (jp2Var.b != null) {
            this.o.post(new Runnable() { // from class: com.oplus.aiunit.vision.ez0
                @Override // java.lang.Runnable
                public final void run() {
                    jp2 jp2Var2 = jp2Var;
                    jp2Var2.b.e(new jjc.a(2, jp2Var2.a, null));
                }
            });
        }
    }

    public boolean C(String str, String str2) {
        return lo4.devicePrimary.fileApi.receiveFile(str, str2);
    }

    @UiThread
    public boolean D(String str, un4.a aVar) {
        lo4.devicePrimary.fileApi.l(str, aVar);
        return true;
    }

    public boolean E(String str, un4.a aVar) {
        lo4.devicePrimary.fileApi.l(str, aVar);
        f2b.o("BTClient", "Register file listener success, uri=" + str);
        return true;
    }

    public boolean F(String str) {
        lo4.devicePrimary.fileApi.rejectFile(str);
        return true;
    }

    public void G(jp4.a aVar) {
        synchronized (this.m) {
            try {
                Iterator<jrf> it = this.m.iterator();
                while (it.hasNext()) {
                    if (it.next().c == aVar) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void H(String str) {
        synchronized (this.l) {
            this.l.remove(str);
        }
    }

    @UiThread
    public String I(String str, String str2, int i, c0i c0iVar) {
        Node nodeX;
        if (!BluetoothAdapter.getDefaultAdapter().isEnabled() || (nodeX = x()) == null) {
            return null;
        }
        d26 d26Var = lo4.devicePrimary;
        String strA = d26Var.fileApi.a(nodeX.getNodeId(), str, i, str2);
        if (c0iVar == null) {
            return strA;
        }
        d26Var.fileApi.l(str, this);
        synchronized (this.l) {
            this.l.put(strA, c0iVar);
        }
        return strA;
    }

    public final gt2 J(@NonNull final jp2 jp2Var) {
        if (BluetoothAdapter.getDefaultAdapter().isEnabled()) {
            this.j.add(jp2Var);
            o();
        } else {
            B(jp2Var);
        }
        return new gt2() { // from class: com.oplus.aiunit.vision.az0
        };
    }

    public gt2 K(MessageEvent messageEvent) {
        return M(messageEvent, null);
    }

    public gt2 L(MessageEvent messageEvent, int i, jjc jjcVar) {
        return J(new jp2(messageEvent, i, jjcVar));
    }

    public gt2 M(MessageEvent messageEvent, jjc jjcVar) {
        return J(new jp2(messageEvent, jjcVar));
    }

    public final void N(@NonNull jp2 jp2Var) {
        if (jp2Var.b != null) {
            m(jp2Var);
        }
        f2b.c("BTClient", "Send Msg:" + jp2Var.a);
        lo4.devicePrimary.messageApi.b(jp2Var.a);
    }

    @UiThread
    public boolean O(String str, un4.a aVar) {
        lo4.devicePrimary.fileApi.i(str, aVar);
        return true;
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void a(String str, yn7 yn7Var) {
        c0i c0iVar;
        f2b.c("BTClient", "onProgressChanged code" + yn7Var.a() + ";progress=" + yn7Var.f());
        synchronized (this.l) {
            c0iVar = this.l.get(yn7Var.h());
        }
        if (c0iVar == null) {
            f2b.c("BTClient", "onProgressChanged callback is null ");
            return;
        }
        f2b.c("BTClient", "onProgressChanged callback=" + c0iVar.toString());
        c0iVar.b(yn7Var);
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void b(String str, yn7 yn7Var) {
        synchronized (this.l) {
            try {
                c0i c0iVarRemove = this.l.remove(yn7Var.h());
                if (c0iVarRemove != null) {
                    c0iVarRemove.a(yn7Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void c(String str, yn7 yn7Var) {
    }

    public void j(int i, int i2, jp4.a aVar) {
        synchronized (this.m) {
            this.m.add(new jrf(aVar, i, i2));
        }
    }

    public void k(jp4.a aVar) {
        synchronized (this.m) {
            this.m.add(new jrf(aVar));
        }
    }

    public void l(up4.a aVar) {
        this.n.add(aVar);
    }

    public final void m(@NonNull jp2 jp2Var) {
        synchronized (this.k) {
            try {
                String strA = A(jp2Var);
                LinkedList<c> linkedList = this.k.get(strA);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                    this.k.put(strA, linkedList);
                }
                c cVar = new c(jp2Var, linkedList);
                linkedList.add(cVar);
                this.o.postDelayed(cVar, jp2Var.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @UiThread
    public boolean n(String str) {
        lo4.devicePrimary.fileApi.cancelFile(str);
        H(str);
        return true;
    }

    public final synchronized void o() {
        b bVar = this.p;
        if (bVar == null || !bVar.b()) {
            b bVar2 = this.p;
            if (bVar2 != null) {
                bVar2.a();
            }
            b bVar3 = new b();
            this.p = bVar3;
            bVar3.start();
        }
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        f2b.c("BTClient", "On Message Received, From MacAddress=" + str + ", msg=" + messageEvent.toString());
        q(str, messageEvent);
        r(str, messageEvent);
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NonNull Node node) {
        f2b.c("BTClient", "Node onPeerConnected, " + node.toString());
        Iterator<up4.a> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().onPeerConnected(node);
        }
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NonNull Node node) {
        f2b.c("BTClient", "Node onPeerDisconnected, " + node.toString());
        Iterator<up4.a> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().onPeerDisconnected(node);
        }
    }

    public void p(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.i.execute(new Runnable() { // from class: com.oplus.aiunit.vision.yy0
            @Override // java.lang.Runnable
            public final void run() {
                gz0.g(str);
            }
        });
    }

    public final void q(final String str, final MessageEvent messageEvent) {
        synchronized (this.k) {
            try {
                LinkedList<c> linkedList = this.k.get(String.valueOf(messageEvent.getServiceId()) + messageEvent.getCommandId());
                if (linkedList != null && linkedList.size() > 0) {
                    c cVarRemoveFirst = linkedList.removeFirst();
                    this.o.removeCallbacks(cVarRemoveFirst);
                    final jp2 jp2Var = cVarRemoveFirst.i;
                    if (jp2Var != null) {
                        this.o.post(new Runnable() { // from class: com.oplus.aiunit.vision.fz0
                            @Override // java.lang.Runnable
                            public final void run() {
                                gz0.f(jp2Var, messageEvent, str);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(final String str, final MessageEvent messageEvent) {
        this.o.post(new Runnable() { // from class: com.oplus.aiunit.vision.cz0
            @Override // java.lang.Runnable
            public final void run() {
                this.i.z(messageEvent, str);
            }
        });
    }

    public List<Node> u() {
        return lo4.managerApi.getConnectedNodes();
    }

    public String v() {
        return lo4.managerApi.getCurrentConnectId();
    }

    public Node w() {
        List<Node> listU = u();
        if (listU == null || listU.size() <= 0) {
            return null;
        }
        return listU.get(0);
    }

    public final Node x() {
        Iterator<Node> it = lo4.managerApi.getConnectedNodes().iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public boolean y() {
        return lo4.managerApi.isCurrentConnected();
    }

    public final /* synthetic */ void z(MessageEvent messageEvent, String str) {
        synchronized (this.m) {
            try {
                for (jrf jrfVar : this.m) {
                    if (jrfVar.a(messageEvent)) {
                        jrfVar.c.onMessageReceived(str, messageEvent);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public gz0() {
        this.i = iw8.e("BTClient");
        this.j = new LinkedBlockingQueue<>();
        this.k = new HashMap();
        this.l = new HashMap();
        this.m = new ArrayList();
        this.n = new CopyOnWriteArrayList<>();
        this.o = new Handler(Looper.getMainLooper());
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.m(this);
        d26Var.nodeApi.h(this);
    }
}
