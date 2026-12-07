package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class tun implements yd7<run> {
    public final v2f<aa3> a;
    public final v2f<aa3> b;
    public final v2f<gqh> c;
    public final v2f<y3o> d;
    public final v2f<zup> e;

    public tun(v2f<aa3> v2fVar, v2f<aa3> v2fVar2, v2f<gqh> v2fVar3, v2f<y3o> v2fVar4, v2f<zup> v2fVar5) {
        this.a = v2fVar;
        this.b = v2fVar2;
        this.c = v2fVar3;
        this.d = v2fVar4;
        this.e = v2fVar5;
    }

    public static tun a(v2f<aa3> v2fVar, v2f<aa3> v2fVar2, v2f<gqh> v2fVar3, v2f<y3o> v2fVar4, v2f<zup> v2fVar5) {
        return new tun(v2fVar, v2fVar2, v2fVar3, v2fVar4, v2fVar5);
    }

    public static run c(aa3 aa3Var, aa3 aa3Var2, gqh gqhVar, y3o y3oVar, zup zupVar) {
        return new run(aa3Var, aa3Var2, gqhVar, y3oVar, zupVar);
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public run get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
