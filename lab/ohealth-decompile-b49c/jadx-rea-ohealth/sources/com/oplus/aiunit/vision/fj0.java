package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public interface fj0 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String strD = oi.b.d();
        a = strD;
        b = strD + "OpenWatchStoreGuide/index.html#/?hasNav=1";
        c = strD + "rtos-soft-store/index.html";
        d = strD + "watch-app-store/index.html";
    }

    static String a(boolean z) {
        String str = rk0.a().c;
        if (z) {
            return d + "?screenType=2&locale=" + str;
        }
        return d + "?locale=" + str;
    }
}
