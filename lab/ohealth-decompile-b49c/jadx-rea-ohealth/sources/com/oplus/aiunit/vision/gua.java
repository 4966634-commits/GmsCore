package com.oplus.aiunit.vision;

import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.heytap.health.base.task.ThreadUtils;

/* loaded from: classes8.dex */
public class gua {
    public static void b(final Lifecycle lifecycle, final LifecycleObserver lifecycleObserver) {
        if (lifecycle == null) {
            throw new NullPointerException("LifecycleUtils lifecycle is null");
        }
        if (lifecycleObserver == null) {
            throw new NullPointerException("LifecycleUtils lifecycleObserver is null");
        }
        if (c()) {
            lifecycle.addObserver(lifecycleObserver);
            return;
        }
        if (ml0.j() || ml0.k()) {
            throw new RuntimeException("addObserver must in main thread");
        }
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fua
            @Override // java.lang.Runnable
            public final void run() {
                lifecycle.addObserver(lifecycleObserver);
            }
        });
        f2b.g("LifecycleUtils", "addLifecycleObeserver: lifecycle is " + lifecycle + " lifecycleObserver is " + lifecycleObserver);
        StringBuilder sb = new StringBuilder();
        sb.append("getStackTraceString ");
        sb.append(Log.getStackTraceString(new Throwable()));
        f2b.o("LifecycleUtils", sb.toString());
    }

    public static boolean c() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
