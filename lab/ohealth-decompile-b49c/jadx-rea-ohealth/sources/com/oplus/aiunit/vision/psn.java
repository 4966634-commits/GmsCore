package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fqh;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public final class psn extends fqh {
    public static final psn i = new psn();

    public static final class a implements Runnable {
        public final Runnable i;
        public final c j;
        public final long k;

        public a(Runnable runnable, c cVar, long j) {
            this.i = runnable;
            this.j = cVar;
            this.k = j;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            if (this.j.l) {
                return;
            }
            long jNow = this.j.now(TimeUnit.MILLISECONDS);
            long j = this.k;
            if (j > jNow) {
                try {
                    Thread.sleep(j - jNow);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    gfh.u(e);
                    return;
                }
            }
            if (this.j.l) {
                return;
            }
            this.i.run();
        }
    }

    public static final class b implements Comparable<b> {
        public final Runnable i;
        public final long j;
        public final int k;
        public volatile boolean l;

        public b(Runnable runnable, Long l, int i) {
            this.i = runnable;
            this.j = l.longValue();
            this.k = i;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iCompare = Long.compare(this.j, bVar.j);
            return iCompare == 0 ? Integer.compare(this.k, bVar.k) : iCompare;
        }
    }

    public static final class c extends fqh.c implements io.reactivex.rxjava3.disposables.a {
        public final PriorityBlockingQueue<b> i = new PriorityBlockingQueue<>();
        public final AtomicInteger j = new AtomicInteger();
        public final AtomicInteger k = new AtomicInteger();
        public volatile boolean l;

        public final class a implements Runnable {
            public final b i;

            public a(b bVar) {
                this.i = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.i.l = true;
                c.this.i.remove(this.i);
            }
        }

        public io.reactivex.rxjava3.disposables.a a(Runnable runnable, long j) {
            if (this.l) {
                return EmptyDisposable.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.k.incrementAndGet());
            this.i.add(bVar);
            if (this.j.getAndIncrement() != 0) {
                return io.reactivex.rxjava3.disposables.a.Z(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.l) {
                b bVarPoll = this.i.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.j.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!bVarPoll.l) {
                    bVarPoll.i.run();
                }
            }
            this.i.clear();
            return EmptyDisposable.INSTANCE;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.l = true;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.l;
        }

        @Override // com.oplus.aiunit.vision.fqh.c
        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable) {
            return a(runnable, now(TimeUnit.MILLISECONDS));
        }

        @Override // com.oplus.aiunit.vision.fqh.c
        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            long jNow = now(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return a(new a(runnable, this, jNow), jNow);
        }
    }

    public static psn a() {
        return i;
    }

    @Override // com.oplus.aiunit.vision.fqh
    public fqh.c createWorker() {
        return new c();
    }

    @Override // com.oplus.aiunit.vision.fqh
    public io.reactivex.rxjava3.disposables.a scheduleDirect(Runnable runnable) {
        gfh.x(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fqh
    public io.reactivex.rxjava3.disposables.a scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) throws InterruptedException {
        try {
            timeUnit.sleep(j);
            gfh.x(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            gfh.u(e);
        }
        return EmptyDisposable.INSTANCE;
    }
}
