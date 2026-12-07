package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.schedulers.SchedulerWhen;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public abstract class fqh {
    static boolean IS_DRIFT_USE_NANOTIME = Boolean.getBoolean("rx3.scheduler.use-nanotime");
    static final long CLOCK_DRIFT_TOLERANCE_NANOSECONDS = computeClockDrift(Long.getLong("rx3.scheduler.drift-tolerance", 15).longValue(), System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes"));

    public static final class a implements io.reactivex.rxjava3.disposables.a, Runnable {
        public final Runnable i;
        public final c j;
        public Thread k;

        public a(Runnable runnable, c cVar) {
            this.i = runnable;
            this.j = cVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (this.k == Thread.currentThread()) {
                c cVar = this.j;
                if (cVar instanceof io.reactivex.rxjava3.internal.schedulers.a) {
                    ((io.reactivex.rxjava3.internal.schedulers.a) cVar).d();
                    return;
                }
            }
            this.j.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.j.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.k = Thread.currentThread();
            try {
                this.i.run();
            } finally {
            }
        }
    }

    public static final class b implements io.reactivex.rxjava3.disposables.a, Runnable {
        public final Runnable i;
        public final c j;
        public volatile boolean k;

        public b(Runnable runnable, c cVar) {
            this.i = runnable;
            this.j = cVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.k = true;
            this.j.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.k) {
                return;
            }
            try {
                this.i.run();
            } catch (Throwable th) {
                dispose();
                gfh.u(th);
                throw th;
            }
        }
    }

    public static abstract class c implements io.reactivex.rxjava3.disposables.a {

        public final class a implements Runnable {
            public final Runnable i;
            public final SequentialDisposable j;
            public final long k;
            public long l;
            public long m;
            public long n;

            public a(long j, Runnable runnable, long j2, SequentialDisposable sequentialDisposable, long j3) {
                this.i = runnable;
                this.j = sequentialDisposable;
                this.k = j3;
                this.m = j2;
                this.n = j;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                long j;
                this.i.run();
                if (this.j.isDisposed()) {
                    return;
                }
                c cVar = c.this;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long jNow = cVar.now(timeUnit);
                long j2 = fqh.CLOCK_DRIFT_TOLERANCE_NANOSECONDS;
                long j3 = jNow + j2;
                long j4 = this.m;
                if (j3 >= j4) {
                    long j5 = this.k;
                    if (jNow >= j4 + j5 + j2) {
                        long j6 = this.k;
                        long j7 = jNow + j6;
                        long j8 = this.l + 1;
                        this.l = j8;
                        this.n = j7 - (j6 * j8);
                        j = j7;
                    } else {
                        long j9 = this.n;
                        long j10 = this.l + 1;
                        this.l = j10;
                        j = j9 + (j10 * j5);
                    }
                }
                this.m = jNow;
                this.j.replace(c.this.schedule(this, j - jNow, timeUnit));
            }
        }

        public long now(TimeUnit timeUnit) {
            return fqh.computeNow(timeUnit);
        }

        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable) {
            return schedule(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract io.reactivex.rxjava3.disposables.a schedule(Runnable runnable, long j, TimeUnit timeUnit);

        public io.reactivex.rxjava3.disposables.a schedulePeriodically(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            Runnable runnableX = gfh.x(runnable);
            long nanos = timeUnit.toNanos(j2);
            long jNow = now(TimeUnit.NANOSECONDS);
            io.reactivex.rxjava3.disposables.a aVarSchedule = schedule(new a(jNow + timeUnit.toNanos(j), runnableX, jNow, sequentialDisposable2, nanos), j, timeUnit);
            if (aVarSchedule == EmptyDisposable.INSTANCE) {
                return aVarSchedule;
            }
            sequentialDisposable.replace(aVarSchedule);
            return sequentialDisposable2;
        }
    }

    public static long clockDriftTolerance() {
        return CLOCK_DRIFT_TOLERANCE_NANOSECONDS;
    }

    public static long computeClockDrift(long j, String str) {
        return "seconds".equalsIgnoreCase(str) ? TimeUnit.SECONDS.toNanos(j) : "milliseconds".equalsIgnoreCase(str) ? TimeUnit.MILLISECONDS.toNanos(j) : TimeUnit.MINUTES.toNanos(j);
    }

    public static long computeNow(TimeUnit timeUnit) {
        return !IS_DRIFT_USE_NANOTIME ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public abstract c createWorker();

    public long now(TimeUnit timeUnit) {
        return computeNow(timeUnit);
    }

    public io.reactivex.rxjava3.disposables.a scheduleDirect(Runnable runnable) {
        return scheduleDirect(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public io.reactivex.rxjava3.disposables.a schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        c cVarCreateWorker = createWorker();
        b bVar = new b(gfh.x(runnable), cVarCreateWorker);
        io.reactivex.rxjava3.disposables.a aVarSchedulePeriodically = cVarCreateWorker.schedulePeriodically(bVar, j, j2, timeUnit);
        return aVarSchedulePeriodically == EmptyDisposable.INSTANCE ? aVarSchedulePeriodically : bVar;
    }

    public void shutdown() {
    }

    public void start() {
    }

    public <S extends fqh & io.reactivex.rxjava3.disposables.a> S when(g98<f28<f28<sk3>>, sk3> g98Var) {
        Objects.requireNonNull(g98Var, "combine is null");
        return new SchedulerWhen(g98Var, this);
    }

    public io.reactivex.rxjava3.disposables.a scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        c cVarCreateWorker = createWorker();
        a aVar = new a(gfh.x(runnable), cVarCreateWorker);
        cVarCreateWorker.schedule(aVar, j, timeUnit);
        return aVar;
    }
}
