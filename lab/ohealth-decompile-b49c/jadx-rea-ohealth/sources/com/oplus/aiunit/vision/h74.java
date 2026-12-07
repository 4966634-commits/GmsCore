package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class h74 {
    public final double a;
    public final double b;
    public final double c;
    public final double d;

    public h74(double d, double d2, double d3, double d4) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
    }

    public double a(double d) {
        return d <= -1.0d ? this.a : d < AudioStats.AUDIO_AMPLITUDE_NONE ? pib.d(this.a, this.b, (d - (-1.0d)) / 1.0d) : d < 0.5d ? pib.d(this.b, this.c, (d - AudioStats.AUDIO_AMPLITUDE_NONE) / 0.5d) : d < 1.0d ? pib.d(this.c, this.d, (d - 0.5d) / 0.5d) : this.d;
    }
}
