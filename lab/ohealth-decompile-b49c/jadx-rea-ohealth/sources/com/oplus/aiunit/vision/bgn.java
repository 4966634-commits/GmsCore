package com.oplus.aiunit.vision;

import java.time.Duration;

/* loaded from: classes12.dex */
public final class bgn {
    public static long a(Duration duration) {
        try {
            return duration.toNanos();
        } catch (ArithmeticException unused) {
            return duration.isNegative() ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
    }
}
