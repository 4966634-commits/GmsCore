package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes9.dex */
public final class yqh implements yd7<xqh> {
    public final v2f<Context> a;
    public final v2f<String> b;
    public final v2f<Integer> c;

    public yqh(v2f<Context> v2fVar, v2f<String> v2fVar2, v2f<Integer> v2fVar3) {
        this.a = v2fVar;
        this.b = v2fVar2;
        this.c = v2fVar3;
    }

    public static yqh a(v2f<Context> v2fVar, v2f<String> v2fVar2, v2f<Integer> v2fVar3) {
        return new yqh(v2fVar, v2fVar2, v2fVar3);
    }

    public static xqh c(Context context, String str, int i) {
        return new xqh(context, str, i);
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xqh get() {
        return c(this.a.get(), this.b.get(), this.c.get().intValue());
    }
}
