package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public class oc5 implements y93 {
    public static final oc5 a = new oc5();

    @NonNull
    public static y93 a() {
        return a;
    }

    @Override // com.oplus.aiunit.vision.y93
    public final long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.oplus.aiunit.vision.y93
    public final long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.oplus.aiunit.vision.y93
    public final long nanoTime() {
        return System.nanoTime();
    }
}
