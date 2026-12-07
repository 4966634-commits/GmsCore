package com.oplus.aiunit.vision;

import android.view.animation.BaseInterpolator;
import androidx.annotation.RequiresApi;
import androidx.camera.video.AudioStats;

@RequiresApi(api = 22)
/* loaded from: classes9.dex */
public class xg2 extends BaseInterpolator {
    public final double a;
    public final double b;
    public final double c;
    public final float d;
    public final double e;
    public float f;
    public double g;
    public boolean h;

    public xg2(double d, double d2) {
        this(d, d2, AudioStats.AUDIO_AMPLITUDE_NONE, 15000.0f);
    }

    public final float a(float f) {
        double dSqrt;
        double dSinh;
        double dCosh;
        double dSinh2;
        double dExp;
        double d = (f >= 0.0f ? f : 0.0f) * this.d;
        double dExp2 = Math.exp((-this.b) * this.a * d);
        double d2 = this.b;
        if (d2 < 1.0d) {
            dSinh = Math.cos(this.g * d);
            dSqrt = this.e;
            dCosh = Math.sin(this.g * d);
        } else {
            if (Double.compare(1.0d, d2) == 0) {
                dExp2 = (this.e * d) + 1.0d;
                dExp = Math.exp((-r1) * this.a);
                dSinh2 = dExp2 * dExp;
                return (float) (1.0d - dSinh2);
            }
            double d3 = this.a;
            double d4 = this.b;
            dSqrt = d3 * Math.sqrt((d4 * d4) - 1.0d);
            if (!this.h) {
                double d5 = f * dSqrt;
                dSinh2 = (dExp2 / dSqrt) * ((((-this.c) + (this.b * this.a)) * Math.sinh(d5)) + (dSqrt * Math.cosh(d5)));
                return (float) (1.0d - dSinh2);
            }
            dExp2 /= dSqrt;
            double d6 = -this.c;
            double d7 = this.b;
            dSinh = (d6 + (this.a * d7)) * Math.sinh(d7 * d);
            dCosh = Math.cosh(this.b * d);
        }
        dExp = dSinh + (dSqrt * dCosh);
        dSinh2 = dExp2 * dExp;
        return (float) (1.0d - dSinh2);
    }

    public float b(float f) {
        double dAbs;
        double d = f >= 0.0f ? f : 0.0f;
        double dExp = Math.exp((-this.d) * this.b * this.a * d);
        double d2 = this.b;
        if (d2 < 1.0d) {
            float f2 = this.d;
            double d3 = this.e;
            double d4 = this.a;
            double d5 = d3 * d2 * d4;
            double d6 = this.g;
            dAbs = Math.abs(dExp * (((-f2) * (d5 + d6) * Math.sin(f2 * d6 * d)) + (f2 * ((d3 * d6) - (d2 * d4)) * Math.cos(this.d * this.g * d))));
        } else if (Double.compare(1.0d, d2) == 0) {
            float f3 = this.d;
            double d7 = this.e;
            double d8 = this.a;
            dAbs = Math.abs(f3 * ((d7 - d8) - (((d7 * f3) * d8) * d)) * Math.exp((-f3) * d8 * d));
        } else {
            double d9 = this.a;
            double d10 = this.b;
            double dSqrt = d9 * Math.sqrt((d10 * d10) - 1.0d);
            float f4 = this.d;
            double d11 = dSqrt * dSqrt;
            double d12 = this.c;
            double d13 = this.b;
            double d14 = this.a;
            double d15 = f4 * ((d11 + ((d12 * d13) * d14)) - (((d13 * d13) * d14) * d14));
            if (this.h) {
                dAbs = Math.abs((dExp / dSqrt) * ((d15 * Math.sinh(f4 * d13 * d)) + (f4 * d13 * (((d13 * d14) - d12) - (d14 * dSqrt)) * Math.cosh(this.d * this.b * d))));
            } else {
                double d16 = (-f4) * d12 * dSqrt;
                double d17 = f;
                dAbs = Math.abs((dExp / dSqrt) * ((d15 * Math.sinh(f4 * dSqrt * d17)) + (d16 * Math.cosh(this.d * dSqrt * d17))));
            }
        }
        return (float) dAbs;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (this.f == -1.0f) {
            float f2 = 1.0f;
            float fA = a(1.0f);
            if (fA != 0.0f && !Float.isNaN(fA)) {
                f2 = fA;
            }
            this.f = f2;
        }
        return a(f) / this.f;
    }

    public xg2(double d, double d2, double d3, float f) {
        this(Math.pow(6.283185307179586d / (d == AudioStats.AUDIO_AMPLITUDE_NONE ? 1.0d : d), 2.0d), 1.0d - d2, d3, 1.0f, f);
    }

    public xg2(double d, double d2, double d3, float f, float f2, boolean z) {
        this(d, d2, d3, f, f2);
        this.h = z;
    }

    public xg2(double d, double d2, double d3, float f, float f2) {
        this.f = -1.0f;
        double dSqrt = Math.sqrt(d <= AudioStats.AUDIO_AMPLITUDE_NONE ? 40.0d : d);
        this.a = dSqrt;
        d2 = d2 <= AudioStats.AUDIO_AMPLITUDE_NONE ? 1.15d : d2;
        this.b = d2;
        double dMin = Math.min(Math.abs(d3), 20000.0d) / (f2 <= 0.0f ? 15000.0f : f2);
        this.c = dMin;
        this.d = f <= 0.0f ? 1.0f : f;
        if (d2 < 1.0d) {
            double dSqrt2 = Math.sqrt(1.0d - (d2 * d2)) * dSqrt;
            this.g = dSqrt2;
            this.e = ((d2 * dSqrt) - dMin) / dSqrt2;
        } else if (Double.compare(1.0d, d2) == 0) {
            this.e = (-dMin) + dSqrt;
        } else {
            this.e = (-dMin) + (d2 * dSqrt);
        }
    }
}
