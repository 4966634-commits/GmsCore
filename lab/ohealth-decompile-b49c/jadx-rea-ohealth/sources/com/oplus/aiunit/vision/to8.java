package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes8.dex */
public class to8 {
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static boolean a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static void b(Runnable runnable) {
        if (a()) {
            runnable.run();
        } else {
            a.post(runnable);
        }
    }

    public static void c(Runnable runnable, long j) {
        a.postDelayed(runnable, j);
    }
}
