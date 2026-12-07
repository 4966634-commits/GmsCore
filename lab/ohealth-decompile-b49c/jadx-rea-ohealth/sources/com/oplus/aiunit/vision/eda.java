package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.functions.Functions;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class eda implements Callable<Void>, io.reactivex.rxjava3.disposables.a {
    public static final FutureTask<Void> n = new FutureTask<>(Functions.b, null);
    public final Runnable i;
    public final ExecutorService l;
    public Thread m;
    public final AtomicReference<Future<?>> k = new AtomicReference<>();
    public final AtomicReference<Future<?>> j = new AtomicReference<>();

    public eda(Runnable runnable, ExecutorService executorService) {
        this.i = runnable;
        this.l = executorService;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.m = Thread.currentThread();
        try {
            this.i.run();
            this.m = null;
            c(this.l.submit(this));
            return null;
        } catch (Throwable th) {
            this.m = null;
            gfh.u(th);
            throw th;
        }
    }

    public void b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.k.get();
            if (future2 == n) {
                future.cancel(this.m != Thread.currentThread());
                return;
            }
        } while (!qxe.a(this.k, future2, future));
    }

    public void c(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.j.get();
            if (future2 == n) {
                future.cancel(this.m != Thread.currentThread());
                return;
            }
        } while (!qxe.a(this.j, future2, future));
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        AtomicReference<Future<?>> atomicReference = this.k;
        FutureTask<Void> futureTask = n;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        if (andSet != null && andSet != futureTask) {
            andSet.cancel(this.m != Thread.currentThread());
        }
        Future<?> andSet2 = this.j.getAndSet(futureTask);
        if (andSet2 == null || andSet2 == futureTask) {
            return;
        }
        andSet2.cancel(this.m != Thread.currentThread());
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.k.get() == n;
    }
}
