package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.heytap.health.base.track.quality.QualityTrack;
import com.heytap.health.base.track.quality.Scenes;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class j8m implements zv4 {
    public String i;
    public volatile int j;
    public final HashMap<String, d> k;
    public List<Runnable> l;
    public boolean m;

    public class a implements up4.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(@NonNull Node node) {
            hnp.d("SyncManager", "[onConnect] --> device on line");
            j8m.this.i(node.getNodeId());
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(@NonNull Node node) {
            hnp.d("SyncManager", "[onDisconnect] --> reset sync manager");
            j8m.this.j(node.getNodeId());
            j8m.this.f();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ String i;

        public b(String str) {
            this.i = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            j8m.this.g(this.i);
        }
    }

    public class c extends r6 {
        public c(Proto.WatchFaceMessage watchFaceMessage) {
            super(watchFaceMessage);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            g7l.a(i == -3 ? 4 : i == -4 ? 3 : 2, 3);
        }
    }

    public static class d {
        public String a;
        public long b;
        public long c;
        public long d;
    }

    public static class e {
        public static final j8m a = new j8m();
    }

    public static j8m c() {
        return e.a;
    }

    public final long d() {
        return SystemClock.elapsedRealtime() + 14400000;
    }

    public void e() {
        this.l.clear();
        this.j = 0;
    }

    public void f() {
        e();
    }

    public final void g(String str) {
        this.i = str;
        this.j = 1;
        d dVar = this.k.get(str);
        if (dVar == null) {
            hnp.b("SyncManager", "[runSync] --> this node not exist, wait onConnect, id=" + kpl.b(str));
            this.j = 0;
            this.m = true;
            QualityTrack.a.d(Scenes.WATCH_FACE_SYNC, "this node not exist");
            return;
        }
        long j = dVar.c;
        long j2 = dVar.d;
        boolean z = d() - j2 > 14400000;
        hnp.d("SyncManager", "[runSync] --> lastSyncTimestamp=" + j2 + ", forceSync=" + z);
        t51 t51VarH = rnp.j().h(str);
        boolean z2 = z || t51VarH == null || t51VarH.d() == null || t51VarH.c() == null || t51VarH.g() == null || t51VarH.g().isEmpty();
        Proto.WatchFaceMessage watchFaceMessageC = qvo.c(2, Proto.MessageBody.getDefaultInstance());
        c cVar = new c(watchFaceMessageC);
        boolean z3 = j2 < j;
        hnp.d("SyncManager", "[runSync] --> run , needSync=" + z3 + ", forceSync=" + z2);
        this.i = str;
        if (j2 != 0 && !z3 && !z2) {
            hnp.d("SyncManager", "[runSync] --> no need sync");
            cVar.a();
            g7l.b(str, -1, 3);
            fxe.c().f();
            return;
        }
        hnp.d("SyncManager", "[runSync] --> run , message=" + watchFaceMessageC.getHeader().getActionAnchor());
        f6c.b().i(watchFaceMessageC, cVar);
    }

    @Override // com.oplus.aiunit.vision.zv4
    public void g8(int i, int i2) {
        String str = "";
        switch (i) {
            case -1:
                str = "数据更新成功";
                break;
            case 0:
                str = "服务器异常";
                break;
            case 1:
                str = "网络异常";
                break;
            case 2:
                str = "设备通信异常, 断联";
                break;
            case 3:
                str = "设备处于小核模式";
                break;
            case 4:
                str = "设备响应超时";
                break;
            case 5:
                str = "无网络";
                break;
            case 6:
                str = "加载中";
                break;
            case 7:
                str = "加载完成,空闲";
                break;
            case 8:
                str = "安装表盘成功";
                break;
            case 9:
                str = "安装表盘失败";
                break;
            case 10:
                str = "不可接收文件状态";
                break;
        }
        hnp.d("SyncManager", "[onDataChanged] --> status = " + i + ", msg=" + str);
        if (i == -1 && i2 == 3) {
            QualityTrack.a.e(Scenes.WATCH_FACE_SYNC);
            d dVar = this.k.get(this.i);
            if (dVar != null) {
                dVar.d = d();
                hnp.a("SyncManager", "[onDataChanged] --> update lastSyncTimestamp=" + dVar.d + ", mac=" + this.i);
            }
        }
        boolean z = (i == 6 || i == 7) ? false : true;
        boolean z2 = i2 == 3;
        if (z && z2) {
            if (this.l.size() <= 0) {
                this.j = 0;
                return;
            }
            hnp.d("SyncManager", "[onDataChanged] --> remove task, run this");
            synchronized (j8m.class) {
                this.j = 0;
                this.l.remove(0).run();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zv4
    public String getDeviceMac() {
        return this.i;
    }

    public void h(String str) {
        synchronized (j8m.class) {
            try {
                if (this.j == 0) {
                    hnp.d("SyncManager", "[startSync] --> status=0, sync right now");
                    g(str);
                } else {
                    hnp.d("SyncManager", "[startSync] --> status=1, add to task");
                    this.l.add(new b(str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void i(String str) {
        try {
            d dVar = this.k.get(str);
            long jD = d();
            if (dVar != null) {
                hnp.a("SyncManager", "[updateNodeConnect] --> node id=" + str + ", update connect=" + jD);
                dVar.b = jD;
            } else {
                hnp.a("SyncManager", "[updateNodeConnect] --> node id=" + str + ", first connect=" + jD);
                d dVar2 = new d();
                dVar2.a = str;
                dVar2.b = jD;
                this.k.put(str, dVar2);
            }
            if (this.m) {
                this.m = false;
                h(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void j(String str) {
        try {
            d dVar = this.k.get(str);
            long jD = d();
            if (dVar != null) {
                hnp.a("SyncManager", "[updateNodeDisConnect] --> node id=" + str + ", update disconnect=" + jD);
                dVar.c = jD;
            } else {
                hnp.b("SyncManager", "[updateNodeDisConnect] --> error = this node never connected,  node id=" + kpl.b(str));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public j8m() {
        this.j = 0;
        this.k = new HashMap<>();
        this.l = new ArrayList();
        this.m = false;
        lo4.devicePrimary.nodeApi.h(new a());
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (currentConnectId != null) {
            i(currentConnectId);
        }
        rnp.j().m(this);
    }
}
