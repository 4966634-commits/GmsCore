package com.oplus.aiunit.vision;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
public class sf4 implements ThreadFactory {
    public static final ThreadFactory m = Executors.defaultThreadFactory();
    public final AtomicLong i = new AtomicLong();
    public final String j;
    public final int k;
    public final StrictMode.ThreadPolicy l;

    public sf4(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        this.j = str;
        this.k = i;
        this.l = threadPolicy;
    }

    public static /* synthetic */ void a(sf4 sf4Var, Runnable runnable) throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(sf4Var.k);
        StrictMode.ThreadPolicy threadPolicy = sf4Var.l;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = m.newThread(new Runnable() { // from class: com.oplus.aiunit.vision.rf4
            @Override // java.lang.Runnable
            public final void run() throws SecurityException, IllegalArgumentException {
                sf4.a(this.i, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.j, Long.valueOf(this.i.getAndIncrement())));
        return threadNewThread;
    }
}
