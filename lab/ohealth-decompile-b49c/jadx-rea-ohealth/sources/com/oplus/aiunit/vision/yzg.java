package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public final class yzg {
    public final ScheduledExecutorService a;
    public final Executor b;
    public final Runnable c;
    public final mfl d;
    public long e;
    public boolean f;
    public ScheduledFuture<?> g;

    public final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!yzg.this.f) {
                yzg.this.g = null;
                return;
            }
            long j = yzg.this.j();
            if (yzg.this.e - j > 0) {
                yzg yzgVar = yzg.this;
                yzgVar.g = yzgVar.a.schedule(new c(), yzg.this.e - j, TimeUnit.NANOSECONDS);
            } else {
                yzg.this.f = false;
                yzg.this.g = null;
                yzg.this.c.run();
            }
        }
    }

    public final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yzg.this.b.execute(new b());
        }
    }

    public yzg(Runnable runnable, Executor executor, ScheduledExecutorService scheduledExecutorService, mfl mflVar) {
        this.c = runnable;
        this.b = executor;
        this.a = scheduledExecutorService;
        this.d = mflVar;
        mflVar.h();
    }

    public void i(boolean z) {
        ScheduledFuture<?> scheduledFuture;
        this.f = false;
        if (!z || (scheduledFuture = this.g) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.g = null;
    }

    public final long j() {
        return this.d.e(TimeUnit.NANOSECONDS);
    }

    public void k(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        long j2 = j() + nanos;
        this.f = true;
        if (j2 - this.e < 0 || this.g == null) {
            ScheduledFuture<?> scheduledFuture = this.g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.g = this.a.schedule(new c(), nanos, TimeUnit.NANOSECONDS);
        }
        this.e = j2;
    }
}
