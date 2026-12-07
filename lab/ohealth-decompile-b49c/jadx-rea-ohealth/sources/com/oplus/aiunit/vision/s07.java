package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes9.dex */
public final class s07 implements yd7<String> {
    public final v2f<Context> a;

    public s07(v2f<Context> v2fVar) {
        this.a = v2fVar;
    }

    public static s07 a(v2f<Context> v2fVar) {
        return new s07(v2fVar);
    }

    public static String c(Context context) {
        return (String) hse.c(q07.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.a.get());
    }
}
