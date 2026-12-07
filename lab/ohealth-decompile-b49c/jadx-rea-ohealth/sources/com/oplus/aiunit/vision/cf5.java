package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class cf5 implements yd7<bf5> {
    public final v2f<Executor> a;
    public final v2f<pz0> b;
    public final v2f<fvp> c;
    public final v2f<o07> d;
    public final v2f<zhm> e;

    public cf5(v2f<Executor> v2fVar, v2f<pz0> v2fVar2, v2f<fvp> v2fVar3, v2f<o07> v2fVar4, v2f<zhm> v2fVar5) {
        this.a = v2fVar;
        this.b = v2fVar2;
        this.c = v2fVar3;
        this.d = v2fVar4;
        this.e = v2fVar5;
    }

    public static cf5 a(v2f<Executor> v2fVar, v2f<pz0> v2fVar2, v2f<fvp> v2fVar3, v2f<o07> v2fVar4, v2f<zhm> v2fVar5) {
        return new cf5(v2fVar, v2fVar2, v2fVar3, v2fVar4, v2fVar5);
    }

    public static bf5 c(Executor executor, pz0 pz0Var, fvp fvpVar, o07 o07Var, zhm zhmVar) {
        return new bf5(executor, pz0Var, fvpVar, o07Var, zhmVar);
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bf5 get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
