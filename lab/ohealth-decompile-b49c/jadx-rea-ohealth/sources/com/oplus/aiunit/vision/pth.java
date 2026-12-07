package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class pth {
    public static void a(float f, float f2, float f3, float f4, boolean z) {
        b(f, f2, f3, f4, z, false);
    }

    public static void b(float f, float f2, float f3, float f4, boolean z, boolean z2) {
        ec8.g.P(f, f2, f3, f4);
        int i = z ? 16640 : 16384;
        if (z2 && ec8.b.e().h) {
            i |= 32768;
        }
        ec8.g.g(i);
    }

    public static void c(ff3 ff3Var) {
        a(ff3Var.a, ff3Var.b, ff3Var.c, ff3Var.d, false);
    }
}
