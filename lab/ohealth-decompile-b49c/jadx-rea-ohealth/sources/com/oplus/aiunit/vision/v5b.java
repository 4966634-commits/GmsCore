package com.oplus.aiunit.vision;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public class v5b implements ThreadFactory {
    public static final AtomicInteger l = new AtomicInteger(1);
    public final ThreadGroup i;
    public final AtomicInteger j = new AtomicInteger(1);
    public final String k;

    public v5b() {
        SecurityManager securityManager = System.getSecurityManager();
        this.i = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.k = "lottie-" + l.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.i, runnable, this.k + this.j.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
