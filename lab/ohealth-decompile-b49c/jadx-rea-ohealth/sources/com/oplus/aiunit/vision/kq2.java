package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class kq2 {
    public static final double[][] k = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};
    public static final double[][] l = {new double[]{1.8620678d, -1.0112547d, 0.14918678d}, new double[]{0.38752654d, 0.62144744d, -0.00897398d}, new double[]{-0.0158415d, -0.03412294d, 1.0499644d}};
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;
    public final double h;
    public final double i;
    public final double[] j = {AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE};

    public kq2(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = d6;
        this.g = d7;
        this.h = d8;
        this.i = d9;
    }

    public static kq2 a(int i) {
        return b(i, amo.k);
    }

    public static kq2 b(int i, amo amoVar) {
        double dL = yg3.l((16711680 & i) >> 16);
        double dL2 = yg3.l((65280 & i) >> 8);
        double dL3 = yg3.l(i & 255);
        return c((0.41233895d * dL) + (0.35762064d * dL2) + (0.18051042d * dL3), (0.2126d * dL) + (0.7152d * dL2) + (0.0722d * dL3), (dL * 0.01932141d) + (dL2 * 0.11916382d) + (dL3 * 0.95034478d), amoVar);
    }

    public static kq2 c(double d, double d2, double d3, amo amoVar) {
        double[][] dArr = k;
        double[] dArr2 = dArr[0];
        double d4 = (dArr2[0] * d) + (dArr2[1] * d2) + (dArr2[2] * d3);
        double[] dArr3 = dArr[1];
        double d5 = (dArr3[0] * d) + (dArr3[1] * d2) + (dArr3[2] * d3);
        double[] dArr4 = dArr[2];
        double d6 = (dArr4[0] * d) + (dArr4[1] * d2) + (dArr4[2] * d3);
        double d7 = amoVar.j()[0] * d4;
        double d8 = amoVar.j()[1] * d5;
        double d9 = amoVar.j()[2] * d6;
        double dPow = Math.pow((amoVar.d() * Math.abs(d7)) / 100.0d, 0.42d);
        double dPow2 = Math.pow((amoVar.d() * Math.abs(d8)) / 100.0d, 0.42d);
        double dPow3 = Math.pow((amoVar.d() * Math.abs(d9)) / 100.0d, 0.42d);
        double dSignum = ((Math.signum(d7) * 400.0d) * dPow) / (dPow + 27.13d);
        double dSignum2 = ((Math.signum(d8) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double dSignum3 = ((Math.signum(d9) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d10 = (((dSignum * 11.0d) + ((-12.0d) * dSignum2)) + dSignum3) / 11.0d;
        double d11 = ((dSignum + dSignum2) - (dSignum3 * 2.0d)) / 9.0d;
        double d12 = dSignum2 * 20.0d;
        double d13 = (((dSignum * 20.0d) + d12) + (21.0d * dSignum3)) / 20.0d;
        double d14 = (((dSignum * 40.0d) + d12) + dSignum3) / 20.0d;
        double degrees = Math.toDegrees(Math.atan2(d11, d10));
        if (degrees < AudioStats.AUDIO_AMPLITUDE_NONE) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double d15 = degrees;
        double radians = Math.toRadians(d15);
        double dPow4 = Math.pow((d14 * amoVar.g()) / amoVar.b(), amoVar.c() * amoVar.k()) * 100.0d;
        double d16 = dPow4 / 100.0d;
        double dC = (4.0d / amoVar.c()) * Math.sqrt(d16) * (amoVar.b() + 4.0d) * amoVar.e();
        double dPow5 = Math.pow(1.64d - Math.pow(0.29d, amoVar.f()), 0.73d) * Math.pow(((((((Math.cos(Math.toRadians(d15 < 20.14d ? d15 + 360.0d : d15) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * amoVar.h()) * amoVar.i()) * Math.hypot(d10, d11)) / (d13 + 0.305d), 0.9d);
        double dSqrt = dPow5 * Math.sqrt(d16);
        double dE = dSqrt * amoVar.e();
        double dSqrt2 = Math.sqrt((dPow5 * amoVar.c()) / (amoVar.b() + 4.0d)) * 50.0d;
        double d17 = (1.7000000000000002d * dPow4) / ((0.007d * dPow4) + 1.0d);
        double dLog1p = Math.log1p(0.0228d * dE) * 43.859649122807014d;
        return new kq2(d15, dSqrt, dPow4, dC, dE, dSqrt2, d17, dLog1p * Math.cos(radians), dLog1p * Math.sin(radians));
    }

    public double d() {
        return this.b;
    }

    public double e() {
        return this.a;
    }

    public double f() {
        return this.c;
    }

    public double[] g(amo amoVar, double[] dArr) {
        double dPow = Math.pow(((d() == AudioStats.AUDIO_AMPLITUDE_NONE || f() == AudioStats.AUDIO_AMPLITUDE_NONE) ? 0.0d : d() / Math.sqrt(f() / 100.0d)) / Math.pow(1.64d - Math.pow(0.29d, amoVar.f()), 0.73d), 1.1111111111111112d);
        double radians = Math.toRadians(e());
        double dCos = (Math.cos(2.0d + radians) + 3.8d) * 0.25d;
        double dB = amoVar.b() * Math.pow(f() / 100.0d, (1.0d / amoVar.c()) / amoVar.k());
        double dH = dCos * 3846.153846153846d * amoVar.h() * amoVar.i();
        double dG = dB / amoVar.g();
        double dSin = Math.sin(radians);
        double dCos2 = Math.cos(radians);
        double d = (((0.305d + dG) * 23.0d) * dPow) / (((dH * 23.0d) + ((11.0d * dPow) * dCos2)) + ((108.0d * dPow) * dSin));
        double d2 = dCos2 * d;
        double d3 = d * dSin;
        double d4 = dG * 460.0d;
        double d5 = (((451.0d * d2) + d4) + (288.0d * d3)) / 1403.0d;
        double d6 = ((d4 - (891.0d * d2)) - (261.0d * d3)) / 1403.0d;
        double d7 = ((d4 - (d2 * 220.0d)) - (d3 * 6300.0d)) / 1403.0d;
        double dSignum = Math.signum(d5) * (100.0d / amoVar.d()) * Math.pow(Math.max(AudioStats.AUDIO_AMPLITUDE_NONE, (Math.abs(d5) * 27.13d) / (400.0d - Math.abs(d5))), 2.380952380952381d);
        double dSignum2 = Math.signum(d6) * (100.0d / amoVar.d()) * Math.pow(Math.max(AudioStats.AUDIO_AMPLITUDE_NONE, (Math.abs(d6) * 27.13d) / (400.0d - Math.abs(d6))), 2.380952380952381d);
        double dSignum3 = Math.signum(d7) * (100.0d / amoVar.d()) * Math.pow(Math.max(AudioStats.AUDIO_AMPLITUDE_NONE, (Math.abs(d7) * 27.13d) / (400.0d - Math.abs(d7))), 2.380952380952381d);
        double d8 = dSignum / amoVar.j()[0];
        double d9 = dSignum2 / amoVar.j()[1];
        double d10 = dSignum3 / amoVar.j()[2];
        double[][] dArr2 = l;
        double[] dArr3 = dArr2[0];
        double d11 = (dArr3[0] * d8) + (dArr3[1] * d9) + (dArr3[2] * d10);
        double[] dArr4 = dArr2[1];
        double d12 = (dArr4[0] * d8) + (dArr4[1] * d9) + (dArr4[2] * d10);
        double[] dArr5 = dArr2[2];
        double d13 = (d8 * dArr5[0]) + (d9 * dArr5[1]) + (d10 * dArr5[2]);
        if (dArr == null) {
            return new double[]{d11, d12, d13};
        }
        dArr[0] = d11;
        dArr[1] = d12;
        dArr[2] = d13;
        return dArr;
    }
}
