package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class ikr {
    public static final Class<?> a = c("libcore.io.Memory");
    public static final boolean b;

    static {
        b = c("org.robolectric.Robolectric") != null;
    }

    public static boolean a() {
        return (a == null || b) ? false : true;
    }

    public static Class<?> b() {
        return a;
    }

    public static <T> Class<T> c(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
