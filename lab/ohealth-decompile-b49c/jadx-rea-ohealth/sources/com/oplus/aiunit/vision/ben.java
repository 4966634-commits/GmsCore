package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class ben implements yd7<aa3> {

    public static final class a {
        public static final ben a = new ben();
    }

    public static ben a() {
        return a.a;
    }

    public static aa3 b() {
        return (aa3) hse.c(aen.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public aa3 get() {
        return b();
    }
}
