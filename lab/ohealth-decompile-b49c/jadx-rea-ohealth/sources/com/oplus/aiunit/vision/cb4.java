package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes9.dex */
public final class cb4 implements yd7<bb4> {
    public final v2f<Context> a;
    public final v2f<aa3> b;
    public final v2f<aa3> c;

    public cb4(v2f<Context> v2fVar, v2f<aa3> v2fVar2, v2f<aa3> v2fVar3) {
        this.a = v2fVar;
        this.b = v2fVar2;
        this.c = v2fVar3;
    }

    public static cb4 a(v2f<Context> v2fVar, v2f<aa3> v2fVar2, v2f<aa3> v2fVar3) {
        return new cb4(v2fVar, v2fVar2, v2fVar3);
    }

    public static bb4 c(Context context, aa3 aa3Var, aa3 aa3Var2) {
        return new bb4(context, aa3Var, aa3Var2);
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bb4 get() {
        return c(this.a.get(), this.b.get(), this.c.get());
    }
}
