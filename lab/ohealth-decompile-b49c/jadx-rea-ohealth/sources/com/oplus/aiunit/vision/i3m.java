package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.oplus.aiunit.vision.np4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.wp4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Queue;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class i3m implements wp4.a {
    public Context a;
    public String b;
    public String c;
    public boolean d;
    public d e;
    public final Queue<q2m> f;
    public final np4.a g;

    public class a extends OobeHelper.a {
        public a() {
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void e(@NonNull String str, @NonNull MessageEvent messageEvent) {
            if (messageEvent.getData() != null) {
                OobeHelper.a.m(23, true);
            } else {
                OobeHelper.a.m(24, false);
            }
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void g(@NonNull Throwable th) {
        }
    }

    public class b extends OobeHelper.a {
        public b() {
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void e(@NonNull String str, @NonNull MessageEvent messageEvent) {
            if (p1f.j(messageEvent.getData()) == 0) {
                OobeHelper.a.m(25, true);
            } else {
                OobeHelper.a.m(26, true);
            }
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void g(@NonNull Throwable th) {
        }
    }

    public class c extends OobeHelper.a {
        public c() {
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void e(@NonNull String str, @NonNull MessageEvent messageEvent) {
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void g(@NonNull Throwable th) {
        }
    }

    public interface d {
        void a(String str);

        void b();

        void c();

        void disconnect(String str);
    }

    public i3m(Context context, String str, String str2, @NotNull Queue<q2m> queue) {
        this(context, str, str2, queue, false);
    }

    @Override // com.oplus.aiunit.vision.wp4.a
    public void a(tq5.c cVar, @NonNull Node node) {
    }

    @Override // com.oplus.aiunit.vision.wp4.a
    public void b(tq5.c cVar, @NonNull Node node) {
        if (node.getNodeId().equals(this.b)) {
            gp4.b("SyncDtaHelper", "device not connect");
            d dVar = this.e;
            if (dVar != null) {
                dVar.disconnect(this.b);
            }
        }
    }

    public final /* synthetic */ void d(tq5.c cVar, String str, MessageEvent messageEvent) {
        gp4.a("SyncDtaHelper", "device start use");
        d dVar = this.e;
        if (dVar != null) {
            dVar.c();
        }
    }

    public void e() {
        gp4.d("SyncDtaHelper", "onDestory");
        this.e = null;
        lo4.deviceMultiple.nodeApi.g(tq5.a.c, this);
        OobeHelper.a.s(this.g);
        this.a = null;
    }

    public void f() {
        gp4.a("SyncDtaHelper", "sendStartUse: ");
        OobeHelper.a.o(this.b, new c());
        if (this.e == null || ((Boolean) ur5.e(this.c).a(new v83())).booleanValue()) {
            return;
        }
        this.e.c();
    }

    public void g() {
        gp4.a("SyncDtaHelper", "sendSyncEnd: ");
        OobeHelper.a.p(this.b, new b());
    }

    public final void h() {
        gp4.a("SyncDtaHelper", "sendSyncStart: ");
        OobeHelper.a.q(this.b, new a());
    }

    public void i(d dVar) {
        this.e = dVar;
    }

    public void j() {
        while (true) {
            q2m q2mVarPoll = this.f.poll();
            if (q2mVarPoll == null) {
                k();
                return;
            }
            gp4.a("SyncDtaHelper", "dispatch:" + q2mVarPoll);
            LocalBroadcastManager.getInstance(this.a).sendBroadcast(new Intent(q2mVarPoll.a()));
            d dVar = this.e;
            if (dVar != null) {
                dVar.a(q2mVarPoll.a());
            }
        }
    }

    public void k() {
        gp4.a("SyncDtaHelper", "syncEnd");
        lo4.businessApi.setOobeStatue(lo4.managerApi.getCurrentConnectId(), true);
        d dVar = this.e;
        if (dVar != null) {
            dVar.b();
        }
        if (this.d || ((Boolean) ur5.e(this.c).a(new v83())).booleanValue()) {
            return;
        }
        g();
    }

    public i3m(Context context, String str, String str2, @NotNull Queue<q2m> queue, boolean z) {
        np4.a aVar = new np4.a() { // from class: com.oplus.aiunit.vision.h3m
            @Override // com.oplus.aiunit.vision.np4.a
            public final void onMessageReceived(tq5.c cVar, String str3, MessageEvent messageEvent) {
                this.i.d(cVar, str3, messageEvent);
            }
        };
        this.g = aVar;
        this.a = context;
        this.b = str;
        this.c = str2;
        this.f = queue;
        this.d = z;
        gp4.a("SyncDtaHelper", "init model:" + this.c + "  mSyncDone:" + this.d + "  syncdata:" + queue);
        OobeHelper.a.f(aVar);
        if (!this.d) {
            if (((Boolean) ur5.e(this.c).a(new v83())).booleanValue()) {
                f();
            } else {
                h();
            }
        }
        lo4.deviceMultiple.nodeApi.i(tq5.a.c, this);
    }
}
