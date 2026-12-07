package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.kjc;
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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes10.dex */
public class jz0 implements jp4.a, un4.a, up4.a {
    public final ExecutorService i;
    public final LinkedBlockingQueue<ip2> j;
    public final Map<String, LinkedList<c>> k;
    public final ConcurrentHashMap<String, b0i> l;
    public final List<irf> m;
    public final CopyOnWriteArrayList<up4.a> n;
    public final Handler o;
    public b p;

    public static class a {
        public static jz0 a = new jz0();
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
                    jz0.this.C((ip2) jz0.this.j.take());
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
        public final ip2 i;
        public final List<c> j;

        public c(@NonNull ip2 ip2Var, List<c> list) {
            this.i = ip2Var;
            this.j = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.j) {
                this.j.remove(this);
                f2b.c("BTClient", "On wait response msg timeout, send msg:" + this.i.a);
                ip2 ip2Var = this.i;
                ip2Var.b.a(new kjc.a(3, ip2Var.a, null));
            }
        }
    }

    public static /* synthetic */ void f(ip2 ip2Var, MessageEvent messageEvent, String str) {
        kjc.a aVar = new kjc.a(1, ip2Var.a, messageEvent);
        aVar.f(str);
        ip2Var.b.a(aVar);
    }

    private synchronized void k() {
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

    private void l(final String str, final MessageEvent messageEvent) {
        synchronized (this.k) {
            try {
                LinkedList<c> linkedList = this.k.get(String.valueOf(messageEvent.getServiceId()) + messageEvent.getCommandId());
                if (linkedList != null && linkedList.size() > 0) {
                    c cVarRemoveFirst = linkedList.removeFirst();
                    this.o.removeCallbacks(cVarRemoveFirst);
                    final ip2 ip2Var = cVarRemoveFirst.i;
                    if (ip2Var != null) {
                        this.o.post(new Runnable() { // from class: com.oplus.aiunit.vision.dz0
                            @Override // java.lang.Runnable
                            public final void run() {
                                jz0.f(ip2Var, messageEvent, str);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void m(final String str, final MessageEvent messageEvent) {
        this.o.post(new Runnable() { // from class: com.oplus.aiunit.vision.bz0
            @Override // java.lang.Runnable
            public final void run() {
                this.i.u(messageEvent, str);
            }
        });
    }

    public static jz0 n() {
        return a.a;
    }

    public static String o(Node node) {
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

    private Node s() {
        List<Node> connectedNodes = lo4.managerApi.getConnectedNodes();
        if (connectedNodes == null) {
            return null;
        }
        Iterator<Node> it = connectedNodes.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(MessageEvent messageEvent, String str) {
        synchronized (this.m) {
            try {
                for (irf irfVar : this.m) {
                    if (irfVar.a(messageEvent)) {
                        irfVar.c.onMessageReceived(str, messageEvent);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ft2 A(MessageEvent messageEvent, int i, kjc kjcVar) {
        return y(new ip2(messageEvent, i, kjcVar));
    }

    public ft2 B(MessageEvent messageEvent, kjc kjcVar) {
        return y(new ip2(messageEvent, kjcVar));
    }

    public final void C(@NonNull ip2 ip2Var) {
        Node nodeS = s();
        if (nodeS == null) {
            w(ip2Var);
            return;
        }
        String strO = o(nodeS);
        if (TextUtils.isEmpty(strO)) {
            w(ip2Var);
            return;
        }
        if (ip2Var.b != null) {
            j(ip2Var);
        }
        f2b.c("BTClient", "Send Msg:" + ip2Var.a);
        lo4.devicePrimary.messageApi.a(strO, ip2Var.a);
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void a(String str, yn7 yn7Var) {
        f2b.c("BTClient", "onProgressChanged code" + yn7Var.a() + ";progress=" + yn7Var.f());
        b0i b0iVar = this.l.get(yn7Var.h());
        if (b0iVar == null) {
            f2b.c("BTClient", "onProgressChanged callback is null ");
            return;
        }
        f2b.c("BTClient", "onProgressChanged callback=" + b0iVar.toString());
        b0iVar.b(yn7Var);
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void b(String str, yn7 yn7Var) {
        b0i b0iVarRemove = this.l.remove(yn7Var.h());
        if (b0iVarRemove != null) {
            b0iVarRemove.a(yn7Var);
        }
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void c(String str, yn7 yn7Var) {
    }

    public void i(up4.a aVar) {
        this.n.add(aVar);
    }

    public final void j(@NonNull ip2 ip2Var) {
        synchronized (this.k) {
            try {
                String strV = v(ip2Var);
                LinkedList<c> linkedList = this.k.get(strV);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                    this.k.put(strV, linkedList);
                }
                c cVar = new c(ip2Var, linkedList);
                linkedList.add(cVar);
                this.o.postDelayed(cVar, ip2Var.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        f2b.c("BTClient", "On Message Received, From MacAddress=" + str + ", msg=" + messageEvent.toString());
        l(str, messageEvent);
        m(str, messageEvent);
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

    public List<Node> p() {
        return lo4.managerApi.getConnectedNodes();
    }

    public String q() {
        List<Node> listP = p();
        if (listP == null) {
            return null;
        }
        for (Node node : listP) {
            if (node != null) {
                return o(node);
            }
        }
        return null;
    }

    public Node r() {
        List<Node> listP = p();
        if (listP == null || listP.size() <= 0) {
            return null;
        }
        return listP.get(0);
    }

    public boolean t() {
        return r() != null;
    }

    public final String v(@NonNull ip2 ip2Var) {
        return String.valueOf(ip2Var.a.getServiceId()) + ip2Var.a.getCommandId();
    }

    public final void w(@NonNull final ip2 ip2Var) {
        if (ip2Var.b != null) {
            this.o.post(new Runnable() { // from class: com.oplus.aiunit.vision.zy0
                @Override // java.lang.Runnable
                public final void run() {
                    ip2 ip2Var2 = ip2Var;
                    ip2Var2.b.a(new kjc.a(2, ip2Var2.a, null));
                }
            });
        }
    }

    @UiThread
    public String x(String str, String str2, int i, b0i b0iVar) {
        Node nodeS;
        if (!BluetoothAdapter.getDefaultAdapter().isEnabled() || (nodeS = s()) == null) {
            return null;
        }
        d26 d26Var = lo4.devicePrimary;
        String strA = d26Var.fileApi.a(nodeS.getNodeId(), str, i, str2);
        if (b0iVar != null && strA != null) {
            d26Var.fileApi.l(str, this);
            this.l.put(strA, b0iVar);
        }
        return strA;
    }

    public final ft2 y(@NonNull final ip2 ip2Var) {
        if (BluetoothAdapter.getDefaultAdapter().isEnabled()) {
            this.j.add(ip2Var);
            k();
        } else {
            w(ip2Var);
        }
        return new ft2() { // from class: com.oplus.aiunit.vision.xy0
        };
    }

    public ft2 z(MessageEvent messageEvent) {
        return B(messageEvent, null);
    }

    public jz0() {
        this.i = iw8.e("BTClient");
        this.j = new LinkedBlockingQueue<>();
        this.k = new HashMap();
        this.l = new ConcurrentHashMap<>();
        this.m = new ArrayList();
        this.n = new CopyOnWriteArrayList<>();
        this.o = new Handler(Looper.getMainLooper());
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.m(this);
        d26Var.nodeApi.h(this);
    }
}
