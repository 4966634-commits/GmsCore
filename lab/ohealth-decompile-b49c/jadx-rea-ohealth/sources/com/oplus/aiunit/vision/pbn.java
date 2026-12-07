package com.oplus.aiunit.vision;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes12.dex */
public class pbn {
    public static final ExecutorService a = iw8.e("gms_thread_pool");

    public static <V> Future<V> a(Callable<V> callable) {
        return a.submit(callable);
    }

    public static void b(Runnable runnable) {
        a.execute(runnable);
    }
}
