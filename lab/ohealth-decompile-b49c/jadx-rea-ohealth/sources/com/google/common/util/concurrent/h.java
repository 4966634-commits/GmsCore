package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.e;
import com.oplus.aiunit.vision.axa;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.e8;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.lwa;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class h {

    public class a implements Executor {
        public final /* synthetic */ Executor i;
        public final /* synthetic */ AbstractFuture j;

        public a(Executor executor, AbstractFuture abstractFuture) {
            this.i = executor;
            this.j = abstractFuture;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.i.execute(runnable);
            } catch (RejectedExecutionException e) {
                this.j.setException(e);
            }
        }
    }

    public static class b extends e8 {
        public final ExecutorService i;

        public b(ExecutorService executorService) {
            this.i = (ExecutorService) jse.s(executorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.i.awaitTermination(j, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.i.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.i.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.i.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.i.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            return this.i.shutdownNow();
        }

        public final String toString() {
            return super.toString() + "[" + this.i + "]";
        }
    }

    public static final class c extends b implements ScheduledExecutorService, axa {
        public final ScheduledExecutorService j;

        public static final class a<V> extends e.a<V> implements lwa<V> {
            public final ScheduledFuture<?> j;

            public a(dwa<V> dwaVar, ScheduledFuture<?> scheduledFuture) {
                super(dwaVar);
                this.j = scheduledFuture;
            }

            @Override // com.oplus.aiunit.vision.z48, java.util.concurrent.Future
            public boolean cancel(boolean z) {
                boolean zCancel = super.cancel(z);
                if (zCancel) {
                    this.j.cancel(z);
                }
                return zCancel;
            }

            @Override // java.lang.Comparable
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.j.compareTo(delayed);
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.j.getDelay(timeUnit);
            }
        }

        public static final class b extends AbstractFuture.i<Void> implements Runnable {
            public final Runnable i;

            public b(Runnable runnable) {
                this.i = (Runnable) jse.s(runnable);
            }

            @Override // com.google.common.util.concurrent.AbstractFuture
            public String pendingToString() {
                return "task=[" + this.i + "]";
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.i.run();
                } catch (Throwable th) {
                    setException(th);
                    throw th;
                }
            }
        }

        public c(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.j = (ScheduledExecutorService) jse.s(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public lwa<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.j.scheduleAtFixedRate(bVar, j, j2, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public lwa<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.j.scheduleWithFixedDelay(bVar, j, j2, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public lwa<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            TrustedListenableFutureTask trustedListenableFutureTaskA = TrustedListenableFutureTask.a(runnable, null);
            return new a(trustedListenableFutureTaskA, this.j.schedule(trustedListenableFutureTaskA, j, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public <V> lwa<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
            TrustedListenableFutureTask trustedListenableFutureTaskB = TrustedListenableFutureTask.b(callable);
            return new a(trustedListenableFutureTaskB, this.j.schedule(trustedListenableFutureTaskB, j, timeUnit));
        }
    }

    public static Executor a() {
        return DirectExecutor.INSTANCE;
    }

    public static axa b(ExecutorService executorService) {
        return executorService instanceof axa ? (axa) executorService : executorService instanceof ScheduledExecutorService ? new c((ScheduledExecutorService) executorService) : new b(executorService);
    }

    public static Executor c(Executor executor, AbstractFuture<?> abstractFuture) {
        jse.s(executor);
        jse.s(abstractFuture);
        return executor == a() ? executor : new a(executor, abstractFuture);
    }
}
