package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* loaded from: classes9.dex */
public final class q1b {
    public static final double a = 1.0d / Math.pow(10.0d, 6.0d);

    public static double a(long j) {
        return (b() - j) * a;
    }

    @TargetApi(17)
    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
