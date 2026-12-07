package io.reactivex.rxjava3.internal.schedulers;

import com.oplus.aiunit.vision.eda;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.jqh;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.qxe;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class b extends fqh {
    public static final RxThreadFactory k;
    public static final ScheduledExecutorService l;
    public final ThreadFactory i;
    public final AtomicReference<ScheduledExecutorService> j;

    public static final class a extends fqh.c {
        public final ScheduledExecutorService i;
        public final kq3 j = new kq3();
        public volatile boolean k;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.i = scheduledExecutorService;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (this.k) {
                return;
            }
            this.k = true;
            this.j.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k;
        }

        @Override // com.oplus.aiunit.vision.fqh.c
        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.k) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(gfh.x(runnable), this.j);
            this.j.a(scheduledRunnable);
            try {
                scheduledRunnable.setFuture(j <= 0 ? this.i.submit((Callable) scheduledRunnable) : this.i.schedule((Callable) scheduledRunnable, j, timeUnit));
                return scheduledRunnable;
            } catch (RejectedExecutionException e) {
                dispose();
                gfh.u(e);
                return EmptyDisposable.INSTANCE;
            }
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        l = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        k = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public b() {
        this(k);
    }

    public static ScheduledExecutorService a(ThreadFactory threadFactory) {
        return jqh.a(threadFactory);
    }

    @Override // com.oplus.aiunit.vision.fqh
    public fqh.c createWorker() {
        return new a(this.j.get());
    }

    @Override // com.oplus.aiunit.vision.fqh
    public io.reactivex.rxjava3.disposables.a scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(gfh.x(runnable), true);
        try {
            scheduledDirectTask.setFuture(j <= 0 ? this.j.get().submit(scheduledDirectTask) : this.j.get().schedule(scheduledDirectTask, j, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            gfh.u(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.fqh
    public io.reactivex.rxjava3.disposables.a schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Runnable runnableX = gfh.x(runnable);
        if (j2 > 0) {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableX, true);
            try {
                scheduledDirectPeriodicTask.setFuture(this.j.get().scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e) {
                gfh.u(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = this.j.get();
        eda edaVar = new eda(runnableX, scheduledExecutorService);
        try {
            edaVar.b(j <= 0 ? scheduledExecutorService.submit(edaVar) : scheduledExecutorService.schedule(edaVar, j, timeUnit));
            return edaVar;
        } catch (RejectedExecutionException e2) {
            gfh.u(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.fqh
    public void shutdown() {
        AtomicReference<ScheduledExecutorService> atomicReference = this.j;
        ScheduledExecutorService scheduledExecutorService = l;
        ScheduledExecutorService andSet = atomicReference.getAndSet(scheduledExecutorService);
        if (andSet != scheduledExecutorService) {
            andSet.shutdownNow();
        }
    }

    @Override // com.oplus.aiunit.vision.fqh
    public void start() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorServiceA = null;
        do {
            scheduledExecutorService = this.j.get();
            if (scheduledExecutorService != l) {
                if (scheduledExecutorServiceA != null) {
                    scheduledExecutorServiceA.shutdown();
                    return;
                }
                return;
            } else if (scheduledExecutorServiceA == null) {
                scheduledExecutorServiceA = a(this.i);
            }
        } while (!qxe.a(this.j, scheduledExecutorService, scheduledExecutorServiceA));
    }

    public b(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.j = atomicReference;
        this.i = threadFactory;
        atomicReference.lazySet(a(threadFactory));
    }
}
