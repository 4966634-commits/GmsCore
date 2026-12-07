package com.oplus.aiunit.vision;

import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class oxr {
    public static long a(long j, TimeUnit timeUnit, TimeUnit timeUnit2) {
        return timeUnit.convert(timeUnit2.convert(j, timeUnit), timeUnit2);
    }
}
