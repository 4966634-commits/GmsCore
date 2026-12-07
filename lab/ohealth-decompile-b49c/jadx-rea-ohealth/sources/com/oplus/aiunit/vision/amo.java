package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class amo {
    public static final amo k = a(50.0d);
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final double[] g;
    public final double h;
    public final double i;
    public final double j;

    public amo(double d, double d2, double d3, double d4, double d5, double d6, double[] dArr, double d7, double d8, double d9) {
        this.f = d;
        this.a = d2;
        this.b = d3;
        this.c = d4;
        this.d = d5;
        this.e = d6;
        this.g = dArr;
        this.h = d7;
        this.i = d8;
        this.j = d9;
    }

    public static amo a(double d) {
        return l(yg3.p(), (yg3.r(50.0d) * 63.66197723675813d) / 100.0d, d, 2.0d, false);
    }

    public static amo l(double[] dArr, double d, double d2, double d3, boolean z) {
        double d4;
        double dExp;
        double dMax = Math.max(0.1d, d2);
        double[][] dArr2 = kq2.k;
        double d5 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d6 = dArr3[0] * d5;
        double d7 = dArr[1];
        double d8 = d6 + (dArr3[1] * d7);
        double d9 = dArr[2];
        double d10 = d8 + (dArr3[2] * d9);
        double[] dArr4 = dArr2[1];
        double d11 = (dArr4[0] * d5) + (dArr4[1] * d7) + (dArr4[2] * d9);
        double[] dArr5 = dArr2[2];
        double d12 = (d5 * dArr5[0]) + (d7 * dArr5[1]) + (d9 * dArr5[2]);
        double d13 = (d3 / 10.0d) + 0.8d;
        double d14 = d13 >= 0.9d ? pib.d(0.59d, 0.69d, (d13 - 0.9d) * 10.0d) : pib.d(0.525d, 0.59d, (d13 - 0.8d) * 10.0d);
        if (z) {
            d4 = 0.1d;
            dExp = 1.0d;
        } else {
            d4 = 0.1d;
            dExp = (1.0d - (Math.exp(((-d) - 42.0d) / 92.0d) * 0.2777777777777778d)) * d13;
        }
        double dA = pib.a(AudioStats.AUDIO_AMPLITUDE_NONE, 1.0d, dExp);
        double[] dArr6 = {(((100.0d / d10) * dA) + 1.0d) - dA, (((100.0d / d11) * dA) + 1.0d) - dA, (((100.0d / d12) * dA) + 1.0d) - dA};
        double d15 = 5.0d * d;
        double d16 = 1.0d / (d15 + 1.0d);
        double d17 = d16 * d16 * d16 * d16;
        double d18 = 1.0d - d17;
        double dCbrt = (d17 * d) + (d18 * d4 * d18 * Math.cbrt(d15));
        double dR = yg3.r(dMax) / dArr[1];
        double dSqrt = Math.sqrt(dR) + 1.48d;
        double dPow = 0.725d / Math.pow(dR, 0.2d);
        double[] dArr7 = {Math.pow(((dArr6[0] * dCbrt) * d10) / 100.0d, 0.42d), Math.pow(((dArr6[1] * dCbrt) * d11) / 100.0d, 0.42d), Math.pow(((dArr6[2] * dCbrt) * d12) / 100.0d, 0.42d)};
        double d19 = dArr7[0];
        double d20 = (d19 * 400.0d) / (d19 + 27.13d);
        double d21 = dArr7[1];
        double d22 = (d21 * 400.0d) / (d21 + 27.13d);
        double d23 = dArr7[2];
        double[] dArr8 = {d20, d22, (400.0d * d23) / (d23 + 27.13d)};
        return new amo(dR, ((dArr8[0] * 2.0d) + dArr8[1] + (dArr8[2] * 0.05d)) * dPow, dPow, dPow, d14, d13, dArr6, dCbrt, Math.pow(dCbrt, 0.25d), dSqrt);
    }

    public double b() {
        return this.a;
    }

    public double c() {
        return this.d;
    }

    public double d() {
        return this.h;
    }

    public double e() {
        return this.i;
    }

    public double f() {
        return this.f;
    }

    public double g() {
        return this.b;
    }

    public double h() {
        return this.e;
    }

    public double i() {
        return this.c;
    }

    public double[] j() {
        return this.g;
    }

    public double k() {
        return this.j;
    }
}
