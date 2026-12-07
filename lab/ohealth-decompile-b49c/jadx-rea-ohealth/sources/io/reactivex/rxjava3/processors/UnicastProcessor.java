package io.reactivex.rxjava3.processors;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.fcd;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.r28;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class UnicastProcessor<T> extends r28<T> {
    public final c4l<T> j;
    public final AtomicReference<Runnable> k;
    public final boolean l;
    public volatile boolean m;
    public Throwable n;
    public volatile boolean p;
    public boolean t;
    public final AtomicReference<itl<? super T>> o = new AtomicReference<>();
    public final AtomicBoolean q = new AtomicBoolean();
    public final BasicIntQueueSubscription<T> r = new UnicastQueueSubscription();
    public final AtomicLong s = new AtomicLong();

    public final class UnicastQueueSubscription extends BasicIntQueueSubscription<T> {
        private static final long serialVersionUID = -4896760517184205454L;

        public UnicastQueueSubscription() {
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
        public void cancel() {
            if (UnicastProcessor.this.p) {
                return;
            }
            UnicastProcessor.this.p = true;
            UnicastProcessor.this.G();
            UnicastProcessor.this.o.lazySet(null);
            if (UnicastProcessor.this.r.getAndIncrement() == 0) {
                UnicastProcessor.this.o.lazySet(null);
                UnicastProcessor unicastProcessor = UnicastProcessor.this;
                if (unicastProcessor.t) {
                    return;
                }
                unicastProcessor.j.clear();
            }
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
        public void clear() {
            UnicastProcessor.this.j.clear();
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
        public boolean isEmpty() {
            return UnicastProcessor.this.j.isEmpty();
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
        public T poll() {
            return UnicastProcessor.this.j.poll();
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                b01.a(UnicastProcessor.this.s, j);
                UnicastProcessor.this.H();
            }
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            UnicastProcessor.this.t = true;
            return 2;
        }
    }

    public UnicastProcessor(int i, Runnable runnable, boolean z) {
        this.j = new c4l<>(i);
        this.k = new AtomicReference<>(runnable);
        this.l = z;
    }

    public static <T> UnicastProcessor<T> D() {
        return new UnicastProcessor<>(f28.a(), null, true);
    }

    public static <T> UnicastProcessor<T> E(int i, Runnable runnable) {
        return F(i, runnable, true);
    }

    public static <T> UnicastProcessor<T> F(int i, Runnable runnable, boolean z) {
        Objects.requireNonNull(runnable, "onTerminate");
        fcd.b(i, "capacityHint");
        return new UnicastProcessor<>(i, runnable, z);
    }

    public boolean C(boolean z, boolean z2, boolean z3, itl<? super T> itlVar, c4l<T> c4lVar) {
        if (this.p) {
            c4lVar.clear();
            this.o.lazySet(null);
            return true;
        }
        if (!z2) {
            return false;
        }
        if (z && this.n != null) {
            c4lVar.clear();
            this.o.lazySet(null);
            itlVar.onError(this.n);
            return true;
        }
        if (!z3) {
            return false;
        }
        Throwable th = this.n;
        this.o.lazySet(null);
        if (th != null) {
            itlVar.onError(th);
        } else {
            itlVar.onComplete();
        }
        return true;
    }

    public void G() {
        Runnable andSet = this.k.getAndSet(null);
        if (andSet != null) {
            andSet.run();
        }
    }

    public void H() {
        if (this.r.getAndIncrement() != 0) {
            return;
        }
        itl<? super T> itlVar = this.o.get();
        int iAddAndGet = 1;
        while (itlVar == null) {
            iAddAndGet = this.r.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                itlVar = this.o.get();
            }
        }
        if (this.t) {
            I(itlVar);
        } else {
            J(itlVar);
        }
    }

    public void I(itl<? super T> itlVar) {
        c4l<T> c4lVar = this.j;
        boolean z = this.l;
        int iAddAndGet = 1;
        while (!this.p) {
            boolean z2 = this.m;
            if (!z && z2 && this.n != null) {
                c4lVar.clear();
                this.o.lazySet(null);
                itlVar.onError(this.n);
                return;
            }
            itlVar.onNext(null);
            if (z2) {
                this.o.lazySet(null);
                Throwable th = this.n;
                if (th != null) {
                    itlVar.onError(th);
                    return;
                } else {
                    itlVar.onComplete();
                    return;
                }
            }
            iAddAndGet = this.r.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        this.o.lazySet(null);
    }

    public void J(itl<? super T> itlVar) {
        c4l<T> c4lVar = this.j;
        boolean z = !this.l;
        int iAddAndGet = 1;
        do {
            long j = this.s.get();
            long j2 = 0;
            while (j != j2) {
                boolean z2 = this.m;
                T tPoll = c4lVar.poll();
                boolean z3 = tPoll == null;
                if (C(z, z2, z3, itlVar, c4lVar)) {
                    return;
                }
                if (z3) {
                    break;
                }
                itlVar.onNext(tPoll);
                j2++;
            }
            if (j == j2 && C(z, this.m, c4lVar.isEmpty(), itlVar, c4lVar)) {
                return;
            }
            if (j2 != 0 && j != Long.MAX_VALUE) {
                this.s.addAndGet(-j2);
            }
            iAddAndGet = this.r.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.m || this.p) {
            return;
        }
        this.m = true;
        G();
        H();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        ExceptionHelper.c(th, "onError called with a null Throwable.");
        if (this.m || this.p) {
            gfh.u(th);
            return;
        }
        this.n = th;
        this.m = true;
        G();
        H();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        ExceptionHelper.c(t, "onNext called with a null value.");
        if (this.m || this.p) {
            return;
        }
        this.j.offer(t);
        H();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (this.m || this.p) {
            ktlVar.cancel();
        } else {
            ktlVar.request(Long.MAX_VALUE);
        }
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        if (this.q.get() || !this.q.compareAndSet(false, true)) {
            EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), itlVar);
            return;
        }
        itlVar.onSubscribe(this.r);
        this.o.set(itlVar);
        if (this.p) {
            this.o.lazySet(null);
        } else {
            H();
        }
    }
}
