package com.oplus.aiunit.vision;

import com.google.common.util.concurrent.TrustedListenableFutureTask;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;

/* loaded from: classes4.dex */
public abstract class e8 extends AbstractExecutorService implements axa, AutoCloseable {
    @Override // com.oplus.aiunit.vision.axa, java.lang.AutoCloseable
    public /* synthetic */ void close() throws InterruptedException {
        ro8.a(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t) {
        return TrustedListenableFutureTask.a(runnable, t);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        return TrustedListenableFutureTask.b(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.oplus.aiunit.vision.axa
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return submit(runnable, (Runnable) obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.oplus.aiunit.vision.axa
    public dwa<?> submit(Runnable runnable) {
        return (dwa) super.submit(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.oplus.aiunit.vision.axa
    public <T> dwa<T> submit(Runnable runnable, T t) {
        return (dwa) super.submit(runnable, (Runnable) t);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.oplus.aiunit.vision.axa
    public <T> dwa<T> submit(Callable<T> callable) {
        return (dwa) super.submit((Callable) callable);
    }
}
