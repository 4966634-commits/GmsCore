package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class moh implements yd7<loh> {
    public final v2f<aa3> a;
    public final v2f<aa3> b;
    public final v2f<p07> c;
    public final v2f<xqh> d;
    public final v2f<String> e;

    public moh(v2f<aa3> v2fVar, v2f<aa3> v2fVar2, v2f<p07> v2fVar3, v2f<xqh> v2fVar4, v2f<String> v2fVar5) {
        this.a = v2fVar;
        this.b = v2fVar2;
        this.c = v2fVar3;
        this.d = v2fVar4;
        this.e = v2fVar5;
    }

    public static moh a(v2f<aa3> v2fVar, v2f<aa3> v2fVar2, v2f<p07> v2fVar3, v2f<xqh> v2fVar4, v2f<String> v2fVar5) {
        return new moh(v2fVar, v2fVar2, v2fVar3, v2fVar4, v2fVar5);
    }

    public static loh c(aa3 aa3Var, aa3 aa3Var2, Object obj, Object obj2, v2f<String> v2fVar) {
        return new loh(aa3Var, aa3Var2, (p07) obj, (xqh) obj2, v2fVar);
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public loh get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e);
    }
}
