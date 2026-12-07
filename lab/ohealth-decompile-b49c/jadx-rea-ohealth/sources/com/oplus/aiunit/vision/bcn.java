package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes12.dex */
public class bcn {
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            a.post(runnable);
        }
    }
}
