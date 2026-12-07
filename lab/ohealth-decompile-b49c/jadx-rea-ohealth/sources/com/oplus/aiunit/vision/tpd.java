package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;

/* loaded from: classes9.dex */
public class tpd {
    public static double a(double d) {
        return d == AudioStats.AUDIO_AMPLITUDE_NONE ? AudioStats.AUDIO_AMPLITUDE_NONE : ((d - 8.0d) * 3.0d) + 25.0d;
    }

    public static double b(double d) {
        return d == AudioStats.AUDIO_AMPLITUDE_NONE ? AudioStats.AUDIO_AMPLITUDE_NONE : ((d - 25.0d) / 3.0d) + 8.0d;
    }

    public static double c(double d) {
        return d == AudioStats.AUDIO_AMPLITUDE_NONE ? AudioStats.AUDIO_AMPLITUDE_NONE : ((d - 194.0d) / 3.62d) + 30.0d;
    }

    public static double d(double d) {
        return d == AudioStats.AUDIO_AMPLITUDE_NONE ? AudioStats.AUDIO_AMPLITUDE_NONE : ((d - 30.0d) * 3.62d) + 194.0d;
    }
}
