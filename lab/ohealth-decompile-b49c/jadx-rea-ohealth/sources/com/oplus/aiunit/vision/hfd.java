package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public class hfd {
    public static Handler a;
    public static AtomicInteger b = new AtomicInteger(0);

    public static synchronized void a(Runnable runnable) {
        try {
            if (a == null) {
                HandlerThread handlerThread = new HandlerThread("olink");
                handlerThread.start();
                a = new Handler(handlerThread.getLooper());
            }
            b.incrementAndGet();
            System.currentTimeMillis();
            a.post(runnable);
        } catch (Throwable th) {
            throw th;
        }
    }
}
