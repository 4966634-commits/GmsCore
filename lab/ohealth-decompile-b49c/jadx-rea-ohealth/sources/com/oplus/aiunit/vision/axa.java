package com.oplus.aiunit.vision;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes4.dex */
public interface axa extends ExecutorService, AutoCloseable {
    @Override // java.lang.AutoCloseable
    /* synthetic */ default void close() throws InterruptedException {
        ro8.a(this);
    }

    @Override // java.util.concurrent.ExecutorService
    dwa<?> submit(Runnable runnable);

    @Override // java.util.concurrent.ExecutorService
    <T> dwa<T> submit(Runnable runnable, T t);

    @Override // java.util.concurrent.ExecutorService
    <T> dwa<T> submit(Callable<T> callable);

    @Override // java.util.concurrent.ExecutorService
    /* bridge */ /* synthetic */ default Future submit(Runnable runnable, Object obj) {
        return submit(runnable, (Runnable) obj);
    }
}
