package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.annotation.NonNull;

/* loaded from: classes4.dex */
public abstract class u4l {
    @NonNull
    public static u4l a(long j, long j2, long j3) {
        return new rx0(j, j2, j3);
    }

    @NonNull
    public static u4l e() {
        return a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    public abstract long b();

    public abstract long c();

    public abstract long d();
}
