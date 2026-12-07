package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class r07 implements yd7<String> {

    public static final class a {
        public static final r07 a = new r07();
    }

    public static r07 a() {
        return a.a;
    }

    public static String b() {
        return (String) hse.c(q07.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
