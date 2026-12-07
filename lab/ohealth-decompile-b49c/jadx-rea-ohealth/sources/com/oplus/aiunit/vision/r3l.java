package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class r3l {
    public static r3l c = b(40.0d, 7.0d);
    public double a;
    public double b;

    public r3l(double d, double d2) {
        this.b = d;
        this.a = d2;
    }

    public static r3l a(double d, double d2) {
        gz1 gz1Var = new gz1(d2, d);
        return b(gz1Var.f(), gz1Var.e());
    }

    public static r3l b(double d, double d2) {
        return new r3l(tpd.d(d), tpd.a(d2));
    }
}
