package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class z3o implements yd7<y3o> {
    public final v2f<Context> a;
    public final v2f<pz0> b;
    public final v2f<o07> c;
    public final v2f<fvp> d;
    public final v2f<Executor> e;
    public final v2f<zhm> f;
    public final v2f<aa3> g;
    public final v2f<aa3> h;
    public final v2f<f93> i;

    public z3o(v2f<Context> v2fVar, v2f<pz0> v2fVar2, v2f<o07> v2fVar3, v2f<fvp> v2fVar4, v2f<Executor> v2fVar5, v2f<zhm> v2fVar6, v2f<aa3> v2fVar7, v2f<aa3> v2fVar8, v2f<f93> v2fVar9) {
        this.a = v2fVar;
        this.b = v2fVar2;
        this.c = v2fVar3;
        this.d = v2fVar4;
        this.e = v2fVar5;
        this.f = v2fVar6;
        this.g = v2fVar7;
        this.h = v2fVar8;
        this.i = v2fVar9;
    }

    public static z3o a(v2f<Context> v2fVar, v2f<pz0> v2fVar2, v2f<o07> v2fVar3, v2f<fvp> v2fVar4, v2f<Executor> v2fVar5, v2f<zhm> v2fVar6, v2f<aa3> v2fVar7, v2f<aa3> v2fVar8, v2f<f93> v2fVar9) {
        return new z3o(v2fVar, v2fVar2, v2fVar3, v2fVar4, v2fVar5, v2fVar6, v2fVar7, v2fVar8, v2fVar9);
    }

    public static y3o c(Context context, pz0 pz0Var, o07 o07Var, fvp fvpVar, Executor executor, zhm zhmVar, aa3 aa3Var, aa3 aa3Var2, f93 f93Var) {
        return new y3o(context, pz0Var, o07Var, fvpVar, executor, zhmVar, aa3Var, aa3Var2, f93Var);
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y3o get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get(), this.h.get(), this.i.get());
    }
}
