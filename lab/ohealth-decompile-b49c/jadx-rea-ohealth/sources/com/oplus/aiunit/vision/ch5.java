package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public class ch5 implements ThreadFactory, Thread.UncaughtExceptionHandler {
    public final AtomicInteger i = new AtomicInteger(1);
    public final String j;

    public ch5(String str) {
        this.j = str + ", thread No.";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.j + this.i.getAndIncrement();
        lm.b("DefaultThreadFactory", String.format("Create a new thread, name is [%s]", str));
        Thread thread = new Thread(runnable, str);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(this);
        return thread;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
        lm.c("DefaultThreadFactory", String.format("Running thread appeared exception! Thread [%s], because [%s]", thread.getName(), th.getMessage()));
    }
}
