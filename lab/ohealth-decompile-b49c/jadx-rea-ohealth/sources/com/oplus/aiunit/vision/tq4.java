package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.oplus.aiunit.vision.sun;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class tq4 extends sun {
    public v2f<Executor> i;
    public v2f<Context> j;
    public v2f k;
    public v2f l;
    public v2f m;
    public v2f<String> n;
    public v2f<loh> o;
    public v2f<SchedulerConfig> p;
    public v2f<fvp> q;
    public v2f<bf5> r;
    public v2f<y3o> s;
    public v2f<zup> t;
    public v2f<run> u;

    public static final class b implements sun.a {
        public Context a;

        public b() {
        }

        @Override // com.oplus.aiunit.vision.sun.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.a = (Context) hse.b(context);
            return this;
        }

        @Override // com.oplus.aiunit.vision.sun.a
        public sun build() {
            hse.a(this.a, Context.class);
            return new tq4(this.a);
        }
    }

    public static sun.a B() {
        return new b();
    }

    public final void C(Context context) {
        this.i = kh6.a(i27.a());
        yd7 yd7VarA = uca.a(context);
        this.j = yd7VarA;
        cb4 cb4VarA = cb4.a(yd7VarA, ben.a(), cen.a());
        this.k = cb4VarA;
        this.l = kh6.a(t6c.a(this.j, cb4VarA));
        this.m = yqh.a(this.j, r07.a(), t07.a());
        this.n = kh6.a(s07.a(this.j));
        this.o = kh6.a(moh.a(ben.a(), cen.a(), u07.a(), this.m, this.n));
        oqh oqhVarB = oqh.b(ben.a());
        this.p = oqhVarB;
        qqh qqhVarA = qqh.a(this.j, this.o, oqhVarB, cen.a());
        this.q = qqhVarA;
        v2f<Executor> v2fVar = this.i;
        v2f v2fVar2 = this.l;
        v2f<loh> v2fVar3 = this.o;
        this.r = cf5.a(v2fVar, v2fVar2, qqhVarA, v2fVar3, v2fVar3);
        v2f<Context> v2fVar4 = this.j;
        v2f v2fVar5 = this.l;
        v2f<loh> v2fVar6 = this.o;
        this.s = z3o.a(v2fVar4, v2fVar5, v2fVar6, this.q, this.i, v2fVar6, ben.a(), cen.a(), this.o);
        v2f<Executor> v2fVar7 = this.i;
        v2f<loh> v2fVar8 = this.o;
        this.t = avp.a(v2fVar7, v2fVar8, this.q, v2fVar8);
        this.u = kh6.a(tun.a(ben.a(), cen.a(), this.r, this.s, this.t));
    }

    @Override // com.oplus.aiunit.vision.sun
    public o07 h() {
        return this.o.get();
    }

    @Override // com.oplus.aiunit.vision.sun
    public run v() {
        return this.u.get();
    }

    public tq4(Context context) {
        C(context);
    }
}
