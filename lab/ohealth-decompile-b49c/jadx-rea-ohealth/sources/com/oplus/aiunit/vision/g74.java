package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class g74 {
    public static double a(double d, double d2) {
        if (d >= AudioStats.AUDIO_AMPLITUDE_NONE && d <= 100.0d) {
            double dR = yg3.r(d);
            double d3 = ((dR + 5.0d) / d2) - 5.0d;
            if (d3 >= AudioStats.AUDIO_AMPLITUDE_NONE && d3 <= 100.0d) {
                double dF = f(dR, d3);
                double dAbs = Math.abs(dF - d2);
                if (dF < d2 && dAbs > 0.04d) {
                    return -1.0d;
                }
                double dN = yg3.n(d3) - 0.4d;
                if (dN >= AudioStats.AUDIO_AMPLITUDE_NONE && dN <= 100.0d) {
                    return dN;
                }
            }
        }
        return -1.0d;
    }

    public static double b(double d, double d2) {
        return Math.max(AudioStats.AUDIO_AMPLITUDE_NONE, a(d, d2));
    }

    public static double c(double d, double d2) {
        if (d >= AudioStats.AUDIO_AMPLITUDE_NONE && d <= 100.0d) {
            double dR = yg3.r(d);
            double d3 = ((dR + 5.0d) * d2) - 5.0d;
            if (d3 >= AudioStats.AUDIO_AMPLITUDE_NONE && d3 <= 100.0d) {
                double dF = f(d3, dR);
                double dAbs = Math.abs(dF - d2);
                if (dF < d2 && dAbs > 0.04d) {
                    return -1.0d;
                }
                double dN = yg3.n(d3) + 0.4d;
                if (dN >= AudioStats.AUDIO_AMPLITUDE_NONE && dN <= 100.0d) {
                    return dN;
                }
            }
        }
        return -1.0d;
    }

    public static double d(double d, double d2) {
        double dC = c(d, d2);
        if (dC < AudioStats.AUDIO_AMPLITUDE_NONE) {
            return 100.0d;
        }
        return dC;
    }

    public static double e(double d, double d2) {
        return f(yg3.r(d), yg3.r(d2));
    }

    public static double f(double d, double d2) {
        double dMax = Math.max(d, d2);
        if (dMax != d2) {
            d = d2;
        }
        return (dMax + 5.0d) / (d + 5.0d);
    }
}
