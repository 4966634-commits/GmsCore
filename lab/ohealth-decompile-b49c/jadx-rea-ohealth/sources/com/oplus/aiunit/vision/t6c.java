package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes9.dex */
public final class t6c implements yd7<s6c> {
    public final v2f<Context> a;
    public final v2f<bb4> b;

    public t6c(v2f<Context> v2fVar, v2f<bb4> v2fVar2) {
        this.a = v2fVar;
        this.b = v2fVar2;
    }

    public static t6c a(v2f<Context> v2fVar, v2f<bb4> v2fVar2) {
        return new t6c(v2fVar, v2fVar2);
    }

    public static s6c c(Context context, Object obj) {
        return new s6c(context, (bb4) obj);
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s6c get() {
        return c(this.a.get(), this.b.get());
    }
}
