package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class dp8 {
    public double a;
    public double b;
    public double c;
    public int d;

    public dp8(int i) {
        g(i);
    }

    public static dp8 a(double d, double d2, double d3) {
        return new dp8(ep8.q(d, d2, d3));
    }

    public static dp8 b(int i) {
        return new dp8(i);
    }

    public double c() {
        return this.b;
    }

    public double d() {
        return this.a;
    }

    public double e() {
        return this.c;
    }

    public dp8 f(amo amoVar) {
        double[] dArrG = kq2.a(h()).g(amoVar, null);
        kq2 kq2VarC = kq2.c(dArrG[0], dArrG[1], dArrG[2], amo.k);
        return a(kq2VarC.e(), kq2VarC.d(), yg3.n(dArrG[1]));
    }

    public final void g(int i) {
        this.d = i;
        kq2 kq2VarA = kq2.a(i);
        this.a = kq2VarA.e();
        this.b = kq2VarA.d();
        this.c = yg3.m(i);
    }

    public int h() {
        return this.d;
    }
}
