package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;

/* loaded from: classes4.dex */
public final class yh6 {
    public static double a(double d) {
        jse.d(!Double.isNaN(d));
        return Math.max(d, AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    public static long b(double d) {
        jse.e(c(d), "not a normal value");
        int exponent = Math.getExponent(d);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static boolean c(double d) {
        return Math.getExponent(d) <= 1023;
    }

    public static boolean d(double d) {
        return Math.getExponent(d) >= -1022;
    }

    public static double e(double d) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(d) & 4503599627370495L) | 4607182418800017408L);
    }
}
