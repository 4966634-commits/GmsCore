package com.oplus.aiunit.vision;

import android.os.Looper;

/* loaded from: classes7.dex */
public class k9o {
    public static void a() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Must be called from the main thread.");
        }
    }
}
