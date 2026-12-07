package com.heytap.log;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.dto.TraceConfigDto;
import com.heytap.log.nx.obus.TaskStatisicsBean;
import com.oplus.aiunit.vision.a2b;
import com.oplus.aiunit.vision.aq9;
import com.oplus.aiunit.vision.bf3;
import com.oplus.aiunit.vision.ckc;
import com.oplus.aiunit.vision.cnh;
import com.oplus.aiunit.vision.g2b;
import com.oplus.aiunit.vision.iim;
import com.oplus.aiunit.vision.ipl;
import com.oplus.aiunit.vision.k1b;
import com.oplus.aiunit.vision.k3o;
import com.oplus.aiunit.vision.kji;
import com.oplus.aiunit.vision.ks;
import com.oplus.aiunit.vision.l94;
import com.oplus.aiunit.vision.ll0;
import com.oplus.aiunit.vision.mw9;
import com.oplus.aiunit.vision.q0b;
import com.oplus.aiunit.vision.qm6;
import com.oplus.aiunit.vision.rla;
import com.oplus.aiunit.vision.rr;
import com.oplus.aiunit.vision.z4l;
import com.oplus.aiunit.vision.zbn;
import java.util.concurrent.atomic.AtomicInteger;
import l80.i;

/* loaded from: classes2.dex */
public class a {
    public static rr r;
    public static final int[] s = {33, 32, 35, 34, 37, 36, 39, 38, 41, 40, 33, 32, 35, 34, 37, 36};
    public k3o a;
    public q0b b;
    public ks d;
    public l94 e;
    public aq9 f;
    public Context g;
    public g2b i;
    public qm6 j;
    public k1b k;
    public i l;
    public com.heytap.log.nx.obus.a m;
    public ckc n;
    public a2b p;
    public kji c = new kji(null);
    public boolean h = false;
    public boolean o = false;
    public AtomicInteger q = new AtomicInteger(0);

    /* renamed from: com.heytap.log.a$a, reason: collision with other inner class name */
    public class RunnableC0462a implements Runnable {
        public RunnableC0462a() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                Thread.sleep(500L);
                a.this.n().b();
            } catch (Exception e) {
                a.this.g("Logger", "clearKitHistoryZipFiles error: " + e.getMessage());
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ String i;
        public final /* synthetic */ a j;
        public final /* synthetic */ i k;

        public b(String str, a aVar, i iVar) {
            this.i = str;
            this.j = aVar;
            this.k = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (a.this.g != null && a.this.l != null) {
                    String strG = cnh.a().g("opush-nx-dto-");
                    if (TextUtils.isEmpty(strG) || !strG.equalsIgnoreCase(this.i)) {
                        cnh.a().n("opush-nx-dto-", this.i);
                    }
                    rla.r().w(a.this.g);
                    if (rla.r().y()) {
                        a.this.g("Logger", "init start using reQueryKitConfig ...");
                        rla.r().f(a.this.l.c(), this.j);
                        rla.r().F(a.this.g, a.this.l.c());
                        if (a.this.a != null) {
                            a.this.a.K(60000L);
                        }
                    }
                    i iVar = this.k;
                    if (iVar != null && iVar.C() != null && this.k.C().a()) {
                        a aVar = a.this;
                        aVar.A(aVar.l.c());
                    }
                    if (a.this.b != null) {
                        a.this.b.e();
                        return;
                    }
                    return;
                }
                a.this.g("Logger", "Logger async init skipped: dependencies not ready");
            } catch (Exception e) {
                a.this.g("Logger", "Logger async init error: " + e.getMessage());
            }
        }
    }

    public class c implements k3o.h {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.k3o.h
        public void a(String str) {
            if (a.this.n != null) {
                a.this.n.b();
            }
        }

        @Override // com.oplus.aiunit.vision.k3o.h
        public void b(TraceConfigDto traceConfigDto) {
            if (a.this.n != null) {
                a.this.n.b();
            }
        }
    }

    public void A(String str) {
        k3o k3oVar = this.a;
        if (k3oVar != null) {
            k3oVar.G(str, new c());
        }
    }

    public void B(TraceConfigDto traceConfigDto, boolean z) {
        v("Logger", "innerMultiUpload userTraceConfigDto : " + traceConfigDto);
        if (traceConfigDto == null) {
            if (z) {
                v("Logger", "Don't need to upload log,no available userTraceConfigDto");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(this.l.c()) || !this.l.c().equalsIgnoreCase(traceConfigDto.getBusiness())) {
            if (z) {
                v("Logger", "Don't match business");
                return;
            }
            return;
        }
        if (System.currentTimeMillis() < traceConfigDto.getEndTime() - 15000) {
            if (z) {
                v("Logger", "Don't need to upload log,not yet to upload");
                return;
            }
            return;
        }
        v("Logger", "start to upload log," + traceConfigDto.getTraceId());
        g("Logger", "uploading , configDto:" + traceConfigDto);
        G(this.l.c(), traceConfigDto.getTraceId() + "", traceConfigDto.getBeginTime(), traceConfigDto.getEndTime(), traceConfigDto.getForce() == 0, this.l.y(), null);
    }

    public boolean C() {
        return this.h || this.p.c();
    }

    public void D(Context context, String str, TaskStatisicsBean taskStatisicsBean) {
        if (t() != null) {
            t().e(context, str, taskStatisicsBean);
        }
    }

    public void E(boolean z) {
        this.h = z;
    }

    public void F(int i) {
        this.q.set(i);
    }

    public void G(String str, String str2, long j, long j2, boolean z, String str3, k3o.l lVar) {
        g("Logger", "uploadMulti:" + this.a);
        k3o k3oVar = this.a;
        if (k3oVar != null) {
            if (lVar != null) {
                k3oVar.M(lVar);
            }
            g("Logger", "uploadMulti , traceId:" + str2);
            this.a.F(new k3o.j(str, j, j2, z, str2, str3), 0L);
        }
    }

    public void H(String str, String str2) {
        this.p.a(4, str, str2);
    }

    public void f(String str, k3o.h hVar) {
        k3o k3oVar = this.a;
        if (k3oVar != null) {
            k3oVar.G(str, hVar);
        }
    }

    public void g(String str, String str2) {
        a2b a2bVar = this.p;
        if (a2bVar != null) {
            a2bVar.a(2, str, str2);
        }
    }

    public void h(String str, String str2) {
        a2b a2bVar = this.p;
        if (a2bVar != null) {
            a2bVar.b(2, str, str2);
        }
    }

    public void i() {
        this.q.getAndDecrement();
    }

    public void j(String str, String str2) {
        this.p.a(5, str, str2);
    }

    public void k(boolean z) {
        q0b q0bVar = this.b;
        if (q0bVar != null) {
            g("Logger", "flush : " + z);
            if (z) {
                q0bVar.b();
            } else {
                q0bVar.f();
            }
        }
    }

    public g2b l() {
        return this.i;
    }

    public Context m() {
        return this.g;
    }

    public qm6 n() {
        return this.j;
    }

    public rla o() {
        return rla.r();
    }

    public i p() {
        return this.l;
    }

    public ckc q() {
        return this.n;
    }

    public int r() {
        return this.q.get();
    }

    public mw9 s() {
        kji kjiVar = this.c;
        return kjiVar != null ? kjiVar : new kji(null);
    }

    public com.heytap.log.nx.obus.a t() {
        return this.m;
    }

    public k3o u() {
        return this.a;
    }

    public void v(String str, String str2) {
        this.p.a(3, str, str2);
    }

    public void w() {
        this.q.getAndIncrement();
    }

    public void x(i iVar) {
        Log.i("Logger", "hlog sdk version : 1.1.4.0");
        if (iVar == null) {
            Log.e("Logger", "init fail,LogConfig is null");
            return;
        }
        if (iVar.f() == null) {
            Log.e("Logger", "init fail,context is null");
            return;
        }
        int iE = iVar.e();
        int iJ = iVar.j();
        String strV = ll0.v(iVar.f());
        if (!TextUtils.isEmpty(strV) && strV.contains(":hlog")) {
            if (iVar.D()) {
                Log.e("Logger", "当前进程名 : " + strV + " 该进程是:hlog 子进程,hlog sdk不进行初始化");
                return;
            }
            return;
        }
        E(iVar.D());
        Context contextF = iVar.f();
        this.g = contextF;
        ll0.x(contextF);
        ll0.y(this.g);
        ll0.A("1.1.4.0");
        this.l = iVar;
        g2b.b bVarG = new g2b.b().c(iVar.d()).l(iVar.v()).d(iVar.i()).g(iVar.s());
        int[] iArr = s;
        this.i = bVarG.f(ipl.b(iArr).getBytes()).e(ipl.b(iArr).getBytes()).i(iVar.o()).j(iVar.p()).b(iVar.b()).k(iVar.r()).h(iVar.k()).a();
        this.p = new a2b(this);
        this.b = new q0b(this);
        qm6 qm6Var = new qm6(this);
        this.j = qm6Var;
        qm6Var.l(iE, iJ, iVar.z());
        this.f = new bf3(this.b);
        ks ksVar = new ks();
        this.d = ksVar;
        kji kjiVar = new kji(this.b, this.j, ksVar, this.k, (bf3) this.f, this);
        this.c = kjiVar;
        this.d.g(this.g, this.f, kjiVar, this);
        this.c.l(iE);
        this.c.m(iJ);
        String strReplace = this.g.getPackageName().replace(".", "");
        this.n = new ckc(this, strReplace);
        k3o k3oVar = new k3o(iVar, this.j, this.c, this);
        this.a = k3oVar;
        k3oVar.L(this.b);
        y();
        zbn.b(new RunnableC0462a());
        if (iVar.E()) {
            z(this.g);
        }
        g("Logger", "sdk version : 1.1.4.0");
        g("Logger", "sdk business : " + ipl.a(this.l.c()));
        zbn.b(new b(strReplace, this, iVar));
    }

    public final void y() {
        if (this.e == null) {
            l94 l94Var = new l94(this.f, this);
            this.e = l94Var;
            l94Var.b(this.g);
        }
        new iim(this.f, this.c).e(this.g);
        r = new rr(this.f, this.c);
    }

    public void z(Context context) {
        this.m = new com.heytap.log.nx.obus.a(this, new z4l.a().a(context).g(this.l.A()).h(this.l.w()).f());
    }
}
