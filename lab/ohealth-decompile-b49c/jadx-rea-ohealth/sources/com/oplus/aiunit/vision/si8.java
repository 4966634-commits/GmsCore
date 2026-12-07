package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.oxa;
import io.grpc.ConnectivityState;
import io.grpc.Status;
import io.grpc.internal.a0;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public final class si8 extends c58 {
    public static final oxa.k r = new c();
    public final oxa h;
    public final oxa.e i;
    public oxa.c j;
    public oxa k;
    public oxa.c l;
    public oxa m;
    public ConnectivityState n;
    public oxa.k o;
    public boolean p;
    public boolean q;

    public class a extends oxa {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.oxa
        public void c(Status status) {
            si8.this.i.f(ConnectivityState.TRANSIENT_FAILURE, new oxa.d(oxa.g.h(status)));
        }

        @Override // com.oplus.aiunit.vision.oxa
        public void d(oxa.i iVar) {
            throw new IllegalStateException("GracefulSwitchLoadBalancer must switch to a load balancing policy before handling ResolvedAddresses");
        }

        @Override // com.oplus.aiunit.vision.oxa
        public void f() {
        }
    }

    public class b extends d58 {
        public oxa a;

        public b() {
        }

        @Override // com.oplus.aiunit.vision.d58, com.oplus.aiunit.vision.oxa.e
        public void f(ConnectivityState connectivityState, oxa.k kVar) {
            if (this.a == si8.this.m) {
                jse.z(si8.this.q, "there's pending lb while current lb has been out of READY");
                si8.this.n = connectivityState;
                si8.this.o = kVar;
                if (connectivityState == ConnectivityState.READY) {
                    si8.this.t();
                    return;
                }
                return;
            }
            if (this.a == si8.this.k) {
                si8.this.q = connectivityState == ConnectivityState.READY;
                if (si8.this.q || si8.this.m == si8.this.h) {
                    si8.this.i.f(connectivityState, kVar);
                } else {
                    si8.this.t();
                }
            }
        }

        @Override // com.oplus.aiunit.vision.d58
        public oxa.e g() {
            return si8.this.i;
        }
    }

    public class c extends oxa.k {
        @Override // com.oplus.aiunit.vision.oxa.k
        public oxa.g a(oxa.h hVar) {
            return oxa.g.i();
        }

        public String toString() {
            return "BUFFER_PICKER";
        }
    }

    public static final class d {
        public final oxa.c a;
        public final Object b;

        public d(oxa.c cVar, Object obj) {
            this.a = (oxa.c) jse.t(cVar, "childFactory");
            this.b = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return jcd.a(this.a, dVar.a) && jcd.a(this.b, dVar.b);
        }

        public int hashCode() {
            return jcd.b(this.a, this.b);
        }

        public String toString() {
            return com.google.common.base.a.d("GracefulSwitchLoadBalancer.Config").d("childFactory", this.a).d("childConfig", this.b).toString();
        }
    }

    public si8(oxa.e eVar) {
        a aVar = new a();
        this.h = aVar;
        this.k = aVar;
        this.m = aVar;
        this.i = (oxa.e) jse.t(eVar, "helper");
    }

    public static Object q(oxa.c cVar, Object obj) {
        return new d(cVar, obj);
    }

    public static kpc.c r(List<Map<String, ?>> list) {
        return s(list, qxa.b());
    }

    public static kpc.c s(List<Map<String, ?>> list, qxa qxaVar) {
        List<a0.a> listA = io.grpc.internal.a0.A(list);
        if (listA == null || listA.isEmpty()) {
            return kpc.c.b(Status.s.r("No child LB config specified"));
        }
        kpc.c cVarY = io.grpc.internal.a0.y(listA, qxaVar);
        if (cVarY.d() != null) {
            Status statusD = cVarY.d();
            return kpc.c.b(Status.s.q(statusD.m()).r(statusD.o()).f("Failed to select child config"));
        }
        a0.b bVar = (a0.b) cVarY.c();
        return kpc.c.a(q(bVar.b(), bVar.a()));
    }

    @Override // com.oplus.aiunit.vision.oxa
    public Status a(oxa.i iVar) {
        if (this.p) {
            return g().a(iVar);
        }
        d dVar = (d) iVar.c();
        u(dVar.a);
        return g().a(iVar.e().d(dVar.b).a());
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void d(oxa.i iVar) {
        if (this.p) {
            g().d(iVar);
            return;
        }
        d dVar = (d) iVar.c();
        u(dVar.a);
        g().d(iVar.e().d(dVar.b).a());
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void f() {
        this.m.f();
        this.k.f();
    }

    @Override // com.oplus.aiunit.vision.c58
    public oxa g() {
        oxa oxaVar = this.m;
        return oxaVar == this.h ? this.k : oxaVar;
    }

    public final void t() {
        this.i.f(this.n, this.o);
        this.k.f();
        this.k = this.m;
        this.j = this.l;
        this.m = this.h;
        this.l = null;
    }

    public final void u(oxa.c cVar) {
        jse.t(cVar, "newBalancerFactory");
        if (cVar.equals(this.l)) {
            return;
        }
        this.m.f();
        this.m = this.h;
        this.l = null;
        this.n = ConnectivityState.CONNECTING;
        this.o = r;
        if (cVar.equals(this.j)) {
            return;
        }
        b bVar = new b();
        oxa oxaVarA = cVar.a(bVar);
        bVar.a = oxaVarA;
        this.m = oxaVarA;
        this.l = cVar;
        if (this.q) {
            return;
        }
        t();
    }
}
