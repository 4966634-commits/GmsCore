package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fqh;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class uq3 extends fqh {
    public static final b k;
    public static final RxThreadFactory l;
    public static final int m = a(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx3.computation-threads", 0).intValue());
    public static final c n;
    public final ThreadFactory i;
    public final AtomicReference<b> j;

    public static final class b {
        public final int a;
        public final c[] b;
        public long c;

        public b(int i, ThreadFactory threadFactory) {
            this.a = i;
            this.b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new c(threadFactory);
            }
        }

        public c a() {
            int i = this.a;
            if (i == 0) {
                return uq3.n;
            }
            c[] cVarArr = this.b;
            long j = this.c;
            this.c = 1 + j;
            return cVarArr[(int) (j % i)];
        }

        public void b() {
            for (c cVar : this.b) {
                cVar.dispose();
            }
        }
    }

    public static final class c extends io.reactivex.rxjava3.internal.schedulers.a {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxComputationShutdown"));
        n = cVar;
        cVar.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        l = rxThreadFactory;
        b bVar = new b(0, rxThreadFactory);
        k = bVar;
        bVar.b();
    }

    public uq3() {
        this(l);
    }

    public static int a(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // com.oplus.aiunit.vision.fqh
    public fqh.c createWorker() {
        return new a(this.j.get().a());
    }

    @Override // com.oplus.aiunit.vision.fqh
    public io.reactivex.rxjava3.disposables.a scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.j.get().a().b(runnable, j, timeUnit);
    }

    @Override // com.oplus.aiunit.vision.fqh
    public io.reactivex.rxjava3.disposables.a schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.j.get().a().c(runnable, j, j2, timeUnit);
    }

    @Override // com.oplus.aiunit.vision.fqh
    public void shutdown() {
        AtomicReference<b> atomicReference = this.j;
        b bVar = k;
        b andSet = atomicReference.getAndSet(bVar);
        if (andSet != bVar) {
            andSet.b();
        }
    }

    @Override // com.oplus.aiunit.vision.fqh
    public void start() {
        b bVar = new b(m, this.i);
        if (qxe.a(this.j, k, bVar)) {
            return;
        }
        bVar.b();
    }

    public uq3(ThreadFactory threadFactory) {
        this.i = threadFactory;
        this.j = new AtomicReference<>(k);
        start();
    }

    public static final class a extends fqh.c {
        public final xva i;
        public final kq3 j;
        public final xva k;
        public final c l;
        public volatile boolean m;

        public a(c cVar) {
            this.l = cVar;
            xva xvaVar = new xva();
            this.i = xvaVar;
            kq3 kq3Var = new kq3();
            this.j = kq3Var;
            xva xvaVar2 = new xva();
            this.k = xvaVar2;
            xvaVar2.a(xvaVar);
            xvaVar2.a(kq3Var);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.k.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.m;
        }

        @Override // com.oplus.aiunit.vision.fqh.c
        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable) {
            return this.m ? EmptyDisposable.INSTANCE : this.l.a(runnable, 0L, TimeUnit.MILLISECONDS, this.i);
        }

        @Override // com.oplus.aiunit.vision.fqh.c
        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.m) {
                return EmptyDisposable.INSTANCE;
            }
            return this.l.a(runnable, j, timeUnit, this.j);
        }
    }
}
