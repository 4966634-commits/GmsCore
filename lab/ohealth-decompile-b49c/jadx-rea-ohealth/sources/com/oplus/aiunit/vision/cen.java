package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class cen implements yd7<aa3> {

    public static final class a {
        public static final cen a = new cen();
    }

    public static cen a() {
        return a.a;
    }

    public static aa3 c() {
        return (aa3) hse.c(aen.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public aa3 get() {
        return c();
    }
}
