package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ej5;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes4.dex */
public class dj5 implements ScheduledExecutorService, AutoCloseable {
    public final ExecutorService i;
    public final ScheduledExecutorService j;

    public dj5(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.i = executorService;
        this.j = scheduledExecutorService;
    }

    public static /* synthetic */ void C(Callable callable, ej5.b bVar) {
        try {
            bVar.set(callable.call());
        } catch (Exception e) {
            bVar.setException(e);
        }
    }

    public static /* synthetic */ void S(Runnable runnable, ej5.b bVar) throws Exception {
        try {
            runnable.run();
        } catch (Exception e) {
            bVar.setException(e);
            throw e;
        }
    }

    public static /* synthetic */ void Y(Runnable runnable, ej5.b bVar) {
        try {
            runnable.run();
        } catch (Exception e) {
            bVar.setException(e);
        }
    }

    public static /* synthetic */ void g0(Runnable runnable, ej5.b bVar) {
        try {
            runnable.run();
            bVar.set(null);
        } catch (Exception e) {
            bVar.setException(e);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.i.awaitTermination(j, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() throws InterruptedException {
        ro8.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.i.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.i.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.i.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.i.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.i.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(final Runnable runnable, final long j, final TimeUnit timeUnit) {
        return new ej5(new ej5.c() { // from class: com.oplus.aiunit.vision.ri5
            @Override // com.oplus.aiunit.vision.ej5.c
            public final ScheduledFuture a(ej5.b bVar) {
                dj5 dj5Var = this.a;
                return dj5Var.j.schedule(new Runnable() { // from class: com.oplus.aiunit.vision.yi5
                    @Override // java.lang.Runnable
                    public final void run() {
                        dj5Var.i.execute(new Runnable() { // from class: com.oplus.aiunit.vision.bj5
                            @Override // java.lang.Runnable
                            public final void run() {
                                dj5.g0(runnable, bVar);
                            }
                        });
                    }
                }, j, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new ej5(new ej5.c() { // from class: com.oplus.aiunit.vision.ui5
            @Override // com.oplus.aiunit.vision.ej5.c
            public final ScheduledFuture a(ej5.b bVar) {
                dj5 dj5Var = this.a;
                return dj5Var.j.scheduleAtFixedRate(new Runnable() { // from class: com.oplus.aiunit.vision.xi5
                    @Override // java.lang.Runnable
                    public final void run() {
                        dj5Var.i.execute(new Runnable() { // from class: com.oplus.aiunit.vision.si5
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                dj5.S(runnable, bVar);
                            }
                        });
                    }
                }, j, j2, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new ej5(new ej5.c() { // from class: com.oplus.aiunit.vision.vi5
            @Override // com.oplus.aiunit.vision.ej5.c
            public final ScheduledFuture a(ej5.b bVar) {
                dj5 dj5Var = this.a;
                return dj5Var.j.scheduleWithFixedDelay(new Runnable() { // from class: com.oplus.aiunit.vision.aj5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.i.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ti5
                            @Override // java.lang.Runnable
                            public final void run() {
                                dj5.Y(runnable, bVar);
                            }
                        });
                    }
                }, j, j2, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.i.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
        return this.i.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.i.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(final Callable<V> callable, final long j, final TimeUnit timeUnit) {
        return new ej5(new ej5.c() { // from class: com.oplus.aiunit.vision.wi5
            @Override // com.oplus.aiunit.vision.ej5.c
            public final ScheduledFuture a(ej5.b bVar) {
                dj5 dj5Var = this.a;
                return dj5Var.j.schedule(new Callable() { // from class: com.oplus.aiunit.vision.zi5
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return dj5Var.i.submit(new Runnable() { // from class: com.oplus.aiunit.vision.cj5
                            @Override // java.lang.Runnable
                            public final void run() {
                                dj5.C(callable, bVar);
                            }
                        });
                    }
                }, j, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.i.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.i.submit(runnable);
    }
}
