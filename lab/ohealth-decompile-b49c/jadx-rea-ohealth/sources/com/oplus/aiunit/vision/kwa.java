package com.oplus.aiunit.vision;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes4.dex */
public class kwa<V> extends FutureTask<V> implements dwa<V> {
    public final g27 i;

    public kwa(Callable<V> callable) {
        super(callable);
        this.i = new g27();
    }

    public static <V> kwa<V> a(Callable<V> callable) {
        return new kwa<>(callable);
    }

    @Override // com.oplus.aiunit.vision.dwa
    public void addListener(Runnable runnable, Executor executor) {
        this.i.a(runnable, executor);
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        this.i.b();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        return nanos <= 2147483647999999999L ? (V) super.get(j, timeUnit) : (V) super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
