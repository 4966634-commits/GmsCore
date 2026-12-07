package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fqh;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.schedulers.RxThreadFactory;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class gga extends fqh {
    public static final RxThreadFactory k;
    public static final RxThreadFactory l;
    public static final c o;
    public static boolean p;
    public static final a q;
    public final ThreadFactory i;
    public final AtomicReference<a> j;
    public static final TimeUnit n = TimeUnit.SECONDS;
    public static final long m = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    public static final class a implements Runnable {
        public final long i;
        public final ConcurrentLinkedQueue<c> j;
        public final kq3 k;
        public final ScheduledExecutorService l;
        public final Future<?> m;
        public final ThreadFactory n;

        public a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            a aVar;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.i = nanos;
            this.j = new ConcurrentLinkedQueue<>();
            this.k = new kq3();
            this.n = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, gga.l);
                aVar = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(aVar, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                aVar = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            aVar.l = scheduledExecutorServiceNewScheduledThreadPool;
            aVar.m = scheduledFutureScheduleWithFixedDelay;
        }

        public static void a(ConcurrentLinkedQueue<c> concurrentLinkedQueue, kq3 kq3Var) {
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jC = c();
            Iterator<c> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (next.e() > jC) {
                    return;
                }
                if (concurrentLinkedQueue.remove(next)) {
                    kq3Var.c(next);
                }
            }
        }

        public static long c() {
            return System.nanoTime();
        }

        public c b() {
            if (this.k.isDisposed()) {
                return gga.o;
            }
            while (!this.j.isEmpty()) {
                c cVarPoll = this.j.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.n);
            this.k.a(cVar);
            return cVar;
        }

        public void d(c cVar) {
            cVar.f(c() + this.i);
            this.j.offer(cVar);
        }

        public void e() {
            this.k.dispose();
            Future<?> future = this.m;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.l;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a(this.j, this.k);
        }
    }

    public static final class b extends fqh.c implements Runnable {
        public final a j;
        public final c k;
        public final AtomicBoolean l = new AtomicBoolean();
        public final kq3 i = new kq3();

        public b(a aVar) {
            this.j = aVar;
            this.k = aVar.b();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (this.l.compareAndSet(false, true)) {
                this.i.dispose();
                if (gga.p) {
                    this.k.a(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.j.d(this.k);
                }
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.l.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.j.d(this.k);
        }

        @Override // com.oplus.aiunit.vision.fqh.c
        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.i.isDisposed() ? EmptyDisposable.INSTANCE : this.k.a(runnable, j, timeUnit, this.i);
        }
    }

    public static final class c extends io.reactivex.rxjava3.internal.schedulers.a {
        public long k;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.k = 0L;
        }

        public long e() {
            return this.k;
        }

        public void f(long j) {
            this.k = j;
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        o = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxCachedThreadScheduler", iMax);
        k = rxThreadFactory;
        l = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax);
        p = Boolean.getBoolean("rx3.io-scheduled-release");
        a aVar = new a(0L, null, rxThreadFactory);
        q = aVar;
        aVar.e();
    }

    public gga() {
        this(k);
    }

    @Override // com.oplus.aiunit.vision.fqh
    public fqh.c createWorker() {
        return new b(this.j.get());
    }

    @Override // com.oplus.aiunit.vision.fqh
    public void shutdown() {
        AtomicReference<a> atomicReference = this.j;
        a aVar = q;
        a andSet = atomicReference.getAndSet(aVar);
        if (andSet != aVar) {
            andSet.e();
        }
    }

    @Override // com.oplus.aiunit.vision.fqh
    public void start() {
        a aVar = new a(m, n, this.i);
        if (qxe.a(this.j, q, aVar)) {
            return;
        }
        aVar.e();
    }

    public gga(ThreadFactory threadFactory) {
        this.i = threadFactory;
        this.j = new AtomicReference<>(q);
        start();
    }
}
