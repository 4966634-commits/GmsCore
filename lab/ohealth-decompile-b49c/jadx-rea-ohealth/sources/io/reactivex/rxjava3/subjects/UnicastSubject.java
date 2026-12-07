package io.reactivex.rxjava3.subjects;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.etl;
import com.oplus.aiunit.vision.fcd;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.sji;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class UnicastSubject<T> extends etl<T> {
    public final c4l<T> i;
    public final AtomicReference<Runnable> k;
    public final boolean l;
    public volatile boolean m;
    public volatile boolean n;
    public Throwable o;
    public boolean r;
    public final AtomicReference<bed<? super T>> j = new AtomicReference<>();
    public final AtomicBoolean p = new AtomicBoolean();
    public final BasicIntQueueDisposable<T> q = new UnicastQueueDisposable();

    public final class UnicastQueueDisposable extends BasicIntQueueDisposable<T> {
        private static final long serialVersionUID = 7926949470189395511L;

        public UnicastQueueDisposable() {
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.sji
        public void clear() {
            UnicastSubject.this.i.clear();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (UnicastSubject.this.m) {
                return;
            }
            UnicastSubject.this.m = true;
            UnicastSubject.this.i1();
            UnicastSubject.this.j.lazySet(null);
            if (UnicastSubject.this.q.getAndIncrement() == 0) {
                UnicastSubject.this.j.lazySet(null);
                UnicastSubject unicastSubject = UnicastSubject.this;
                if (unicastSubject.r) {
                    return;
                }
                unicastSubject.i.clear();
            }
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return UnicastSubject.this.m;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.sji
        public boolean isEmpty() {
            return UnicastSubject.this.i.isEmpty();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.sji
        public T poll() {
            return UnicastSubject.this.i.poll();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            UnicastSubject.this.r = true;
            return 2;
        }
    }

    public UnicastSubject(int i, Runnable runnable, boolean z) {
        this.i = new c4l<>(i);
        this.k = new AtomicReference<>(runnable);
        this.l = z;
    }

    public static <T> UnicastSubject<T> g1() {
        return new UnicastSubject<>(ocd.g(), null, true);
    }

    public static <T> UnicastSubject<T> h1(int i, Runnable runnable) {
        fcd.b(i, "capacityHint");
        Objects.requireNonNull(runnable, "onTerminate");
        return new UnicastSubject<>(i, runnable, true);
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        if (this.p.get() || !this.p.compareAndSet(false, true)) {
            EmptyDisposable.error(new IllegalStateException("Only a single observer allowed."), bedVar);
            return;
        }
        bedVar.onSubscribe(this.q);
        this.j.lazySet(bedVar);
        if (this.m) {
            this.j.lazySet(null);
        } else {
            j1();
        }
    }

    public void i1() {
        Runnable runnable = this.k.get();
        if (runnable == null || !qxe.a(this.k, runnable, null)) {
            return;
        }
        runnable.run();
    }

    public void j1() {
        if (this.q.getAndIncrement() != 0) {
            return;
        }
        bed<? super T> bedVar = this.j.get();
        int iAddAndGet = 1;
        while (bedVar == null) {
            iAddAndGet = this.q.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                bedVar = this.j.get();
            }
        }
        if (this.r) {
            k1(bedVar);
        } else {
            l1(bedVar);
        }
    }

    public void k1(bed<? super T> bedVar) {
        c4l<T> c4lVar = this.i;
        boolean z = this.l;
        int iAddAndGet = 1;
        while (!this.m) {
            boolean z2 = this.n;
            if (!z && z2 && n1(c4lVar, bedVar)) {
                return;
            }
            bedVar.onNext(null);
            if (z2) {
                m1(bedVar);
                return;
            } else {
                iAddAndGet = this.q.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        this.j.lazySet(null);
    }

    public void l1(bed<? super T> bedVar) {
        c4l<T> c4lVar = this.i;
        boolean z = this.l;
        boolean z2 = true;
        int iAddAndGet = 1;
        while (!this.m) {
            boolean z3 = this.n;
            T tPoll = this.i.poll();
            boolean z4 = tPoll == null;
            if (z3) {
                if (!z && z2) {
                    if (n1(c4lVar, bedVar)) {
                        return;
                    } else {
                        z2 = false;
                    }
                }
                if (z4) {
                    m1(bedVar);
                    return;
                }
            }
            if (z4) {
                iAddAndGet = this.q.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                bedVar.onNext(tPoll);
            }
        }
        this.j.lazySet(null);
        c4lVar.clear();
    }

    public void m1(bed<? super T> bedVar) {
        this.j.lazySet(null);
        Throwable th = this.o;
        if (th != null) {
            bedVar.onError(th);
        } else {
            bedVar.onComplete();
        }
    }

    public boolean n1(sji<T> sjiVar, bed<? super T> bedVar) {
        Throwable th = this.o;
        if (th == null) {
            return false;
        }
        this.j.lazySet(null);
        sjiVar.clear();
        bedVar.onError(th);
        return true;
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        if (this.n || this.m) {
            return;
        }
        this.n = true;
        i1();
        j1();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        ExceptionHelper.c(th, "onError called with a null Throwable.");
        if (this.n || this.m) {
            gfh.u(th);
            return;
        }
        this.o = th;
        this.n = true;
        i1();
        j1();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        ExceptionHelper.c(t, "onNext called with a null value.");
        if (this.n || this.m) {
            return;
        }
        this.i.offer(t);
        j1();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(a aVar) {
        if (this.n || this.m) {
            aVar.dispose();
        }
    }
}
