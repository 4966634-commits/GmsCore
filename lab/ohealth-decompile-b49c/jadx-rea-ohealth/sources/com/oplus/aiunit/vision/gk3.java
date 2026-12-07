package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public class gk3 {
    public static float a = 0.008333334f;
    public static float b = 0.1f;
    public static float c = 160.0f;

    public static float a(float f) {
        return (qib.c(f) * 2.8600001f) + 2.2141f;
    }

    public static boolean b(float f) {
        return f < b;
    }

    public static float c(float f) {
        return f * c;
    }

    public static float d(float f) {
        return f / c;
    }

    public static void e(float f) {
        c = (f * 55.0f) + 0.5f;
        b = d(0.1f);
    }

    public static void f(float f) {
        a = f;
    }
}
