package com.oplus.aiunit.vision;

import android.os.SystemClock;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class k8m implements aw4 {
    public String i;
    public volatile int j;
    public final HashMap<String, c> k;
    public final List<Runnable> l;
    public final ExecutorService m;
    public boolean n;

    public class a implements up4.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public synchronized void onPeerConnected(Node node) {
            try {
                Watch watchQ = WearOsHelper.a.q(node.getNodeId());
                if (watchQ == null || watchQ.isConnected().getCurrentValue() == null) {
                    hnp.d("SyncManager", "[onConnect] --> device on line");
                } else {
                    hnp.d("SyncManager", "[WatchObser][onConnect] --> device on line, watch state:" + watchQ.isConnected().getCurrentValue() + " watch isConnected:" + watchQ.isConnected().getCurrentValue().getZza());
                }
                k8m.this.m(node.getNodeId());
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public synchronized void onPeerDisconnected(Node node) {
            hnp.d("SyncManager", "[onDisconnect] --> reset sync manager");
            k8m.this.n(node.getNodeId());
            k8m.this.j();
        }
    }

    public class b extends s6 {
        public b(Proto.WatchFaceMessage watchFaceMessage, boolean z) {
            super(watchFaceMessage, z);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            h7l.a(i == -3 ? 4 : i == -4 ? 3 : 2, 3);
        }
    }

    public static class c {
        public String a;
        public long b;
        public long c;
        public long d;
    }

    public static class d {
        public static final k8m a = new k8m();
    }

    public static k8m f() {
        return d.a;
    }

    private long g() {
        return SystemClock.elapsedRealtime() + 3600000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void h(String str) {
        this.j = 1;
        c cVar = this.k.get(str);
        if (cVar == null) {
            hnp.b("SyncManager", "[runSync] --> this node not exist, wait onConnect, id=" + kpl.b(str));
            this.j = 0;
            this.n = true;
            return;
        }
        long j = cVar.c;
        long j2 = cVar.d;
        boolean z = g() - j2 > 3600000;
        hnp.d("SyncManager", "[runSync] --> lastSyncTimestamp=" + j2 + ", forceSync=" + z);
        u51 u51VarK = onp.l().k(str);
        boolean z2 = z || u51VarK == null || u51VarK.h() == null || u51VarK.e() == null || u51VarK.k() == null || u51VarK.k().isEmpty();
        int iU = eb4.a().u(str);
        hnp.d("SyncManager", "[runSync] --> forceSync check=" + z2 + " count " + iU);
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(2, Proto.MessageEnhanceBody.newBuilder().setSyncMode(Proto.SyncMode.newBuilder().setForceSync(z2 ? 1 : 2).setIsClearHealth(iU == 0 ? 1 : 2).build()).build());
        b bVar = new b(watchFaceMessageB, true);
        boolean z3 = j2 < j;
        hnp.d("SyncManager", "[runSync] --> run , needSync=" + z3 + ", forceSync=" + z2);
        if (j2 != 0 && !z3 && !z2) {
            hnp.d("SyncManager", "[runSync] --> no need sync");
            bVar.a();
            h7l.d(str, new rh1(-1, 3));
            cxe.e().h();
            return;
        }
        this.i = str;
        bVar.j();
        hnp.d("SyncManager", "[runSync] --> run , message=" + watchFaceMessageB.getHeader().getActionAnchor());
        e6c.b().i(watchFaceMessageB, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void n(String str) {
        try {
            c cVar = this.k.get(str);
            long jG = g();
            if (cVar != null) {
                hnp.a("SyncManager", "[updateNodeDisConnect] --> node id=" + str + ", update disconnect=" + jG);
                cVar.c = jG;
            } else {
                hnp.b("SyncManager", "[updateNodeDisConnect] --> error = this node never connected,  node id=" + d7b.a(str));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d() {
        Iterator<Map.Entry<String, c>> it = this.k.entrySet().iterator();
        while (it.hasNext()) {
            c value = it.next().getValue();
            value.b = 0L;
            value.c = 0L;
            value.d = 0L;
        }
    }

    public void e() {
        j();
        d();
    }

    @Override // com.oplus.aiunit.vision.aw4
    public synchronized String getDeviceMac() {
        return this.i;
    }

    public final /* synthetic */ void i(final String str, add addVar) throws Throwable {
        synchronized (k8m.class) {
            try {
                if (this.j == 0) {
                    hnp.d("SyncManager", "[startSync] --> status=0, sync right now");
                    h(str);
                } else {
                    hnp.d("SyncManager", "[startSync] --> status=1, add to task");
                    this.l.add(new Runnable() { // from class: com.oplus.aiunit.vision.i8m
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.h(str);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j() {
        this.l.clear();
        this.j = 0;
    }

    public synchronized void l(final String str) {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.h8m
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.i(str, addVar);
            }
        }).D0(mqh.b(this.m)).h0(mqh.d()).c();
    }

    public synchronized void m(String str) {
        try {
            c cVar = this.k.get(str);
            long jG = g();
            if (cVar != null) {
                hnp.a("SyncManager", "[updateNodeConnect] --> node id=" + str + ", update connect=" + jG);
                cVar.b = jG;
            } else {
                hnp.a("SyncManager", "[updateNodeConnect] --> node id=" + str + ", first connect=" + jG);
                c cVar2 = new c();
                cVar2.a = str;
                cVar2.b = jG;
                this.k.put(str, cVar2);
            }
            if (this.n) {
                this.n = false;
                l(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.aw4
    public synchronized void v7(rh1 rh1Var) {
        c cVar;
        try {
            int iB = rh1Var.b();
            int iA = rh1Var.a();
            hnp.d("SyncManager", "[onDataChanged] --> status = " + iB + ", cmd=" + iA);
            if (iB == -1 && iA == 3 && (cVar = this.k.get(this.i)) != null) {
                cVar.d = g();
                hnp.a("SyncManager", "[onDataChanged] --> update lastSyncTimestamp=" + cVar.d + ", mMacAddress=" + this.i);
            }
            if (iB <= 5 && iB >= -1 && iA == 3) {
                if (this.l.size() > 0) {
                    hnp.d("SyncManager", "[onDataChanged] --> remove task, run this");
                    this.l.remove(0).run();
                } else {
                    this.j = 0;
                    hnp.d("SyncManager", "[onDataChanged] --> task is empty, status = 0");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public k8m() {
        this.i = "";
        this.j = 0;
        this.k = new HashMap<>();
        this.l = new ArrayList();
        this.n = false;
        this.m = Executors.newSingleThreadExecutor();
        vs3.d().c(new a());
        onp.l().o(this);
    }
}
