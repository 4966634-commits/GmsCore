package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class avp implements yd7<zup> {
    public final v2f<Executor> a;
    public final v2f<o07> b;
    public final v2f<fvp> c;
    public final v2f<zhm> d;

    public avp(v2f<Executor> v2fVar, v2f<o07> v2fVar2, v2f<fvp> v2fVar3, v2f<zhm> v2fVar4) {
        this.a = v2fVar;
        this.b = v2fVar2;
        this.c = v2fVar3;
        this.d = v2fVar4;
    }

    public static avp a(v2f<Executor> v2fVar, v2f<o07> v2fVar2, v2f<fvp> v2fVar3, v2f<zhm> v2fVar4) {
        return new avp(v2fVar, v2fVar2, v2fVar3, v2fVar4);
    }

    public static zup c(Executor executor, o07 o07Var, fvp fvpVar, zhm zhmVar) {
        return new zup(executor, o07Var, fvpVar, zhmVar);
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zup get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
