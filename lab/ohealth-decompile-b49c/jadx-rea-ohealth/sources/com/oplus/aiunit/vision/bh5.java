package com.oplus.aiunit.vision;

import android.support.annotation.NonNull;
import com.alibaba.android.arouter.facade.template.ILogger;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public class bh5 implements ThreadFactory {
    public static final AtomicInteger l = new AtomicInteger(1);
    public final AtomicInteger i = new AtomicInteger(1);
    public final ThreadGroup j;
    public final String k;

    public class a implements Thread.UncaughtExceptionHandler {
        public a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            u1.c.info(ILogger.defaultTag, "Running task appeared exception! Thread [" + thread.getName() + "], because [" + th.getMessage() + "]");
        }
    }

    public bh5() {
        SecurityManager securityManager = System.getSecurityManager();
        this.j = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        this.k = "ARouter task pool No." + l.getAndIncrement() + ", thread No.";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NonNull Runnable runnable) {
        String str = this.k + this.i.getAndIncrement();
        u1.c.info(ILogger.defaultTag, "Thread production, name is [" + str + "]");
        Thread thread = new Thread(this.j, runnable, str, 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(new a());
        return thread;
    }
}
