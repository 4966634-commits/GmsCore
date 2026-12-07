package com.oplus.aiunit.vision;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class l09 implements ThreadFactory {
    public static final AtomicInteger m = new AtomicInteger(1);
    public final ThreadGroup i;
    public final AtomicInteger j;
    public final String k;
    public final int l;

    public l09(String str) {
        this(str, 5);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.i, runnable, this.k + this.j.getAndIncrement(), 0L);
        if (lmm.a) {
            f2b.c("HealthThreadFactory", "newThread name: " + thread.getName());
        }
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        thread.setPriority(this.l);
        return thread;
    }

    public l09(String str, int i) {
        this.j = new AtomicInteger(1);
        this.l = i;
        SecurityManager securityManager = System.getSecurityManager();
        this.i = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        String str2 = str + "#" + m.getAndIncrement() + "#";
        this.k = str2;
        if (lmm.a) {
            f2b.c("HealthThreadFactory", "namePrefix: " + str2);
        }
    }
}
