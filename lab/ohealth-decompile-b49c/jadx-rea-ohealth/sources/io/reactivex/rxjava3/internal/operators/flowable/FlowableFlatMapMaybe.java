package io.reactivex.rxjava3.internal.operators.flowable;

import android.R;
import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.x7;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class FlowableFlatMapMaybe<T, R> extends x7<T, R> {
    public final g98<? super T, ? extends ljb<? extends R>> k;
    public final boolean l;
    public final int m;

    public static final class FlatMapMaybeSubscriber<T, R> extends AtomicInteger implements v28<T>, ktl {
        private static final long serialVersionUID = 8600231336733376951L;
        volatile boolean cancelled;
        final boolean delayErrors;
        final itl<? super R> downstream;
        final g98<? super T, ? extends ljb<? extends R>> mapper;
        final int maxConcurrency;
        ktl upstream;
        final AtomicLong requested = new AtomicLong();
        final kq3 set = new kq3();
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicInteger active = new AtomicInteger(1);
        final AtomicReference<c4l<R>> queue = new AtomicReference<>();

        public final class InnerObserver extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements ijb<R>, io.reactivex.rxjava3.disposables.a {
            private static final long serialVersionUID = -502562646270949838L;

            public InnerObserver() {
            }

            @Override // io.reactivex.rxjava3.disposables.a
            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.rxjava3.disposables.a
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(get());
            }

            @Override // com.oplus.aiunit.vision.ijb
            public void onComplete() {
                FlatMapMaybeSubscriber.this.innerComplete(this);
            }

            @Override // com.oplus.aiunit.vision.ijb
            public void onError(Throwable th) {
                FlatMapMaybeSubscriber.this.innerError(this, th);
            }

            @Override // com.oplus.aiunit.vision.ijb
            public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
                DisposableHelper.setOnce(this, aVar);
            }

            @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
            public void onSuccess(R r) {
                FlatMapMaybeSubscriber.this.innerSuccess(this, r);
            }
        }

        public FlatMapMaybeSubscriber(itl<? super R> itlVar, g98<? super T, ? extends ljb<? extends R>> g98Var, boolean z, int i) {
            this.downstream = itlVar;
            this.mapper = g98Var;
            this.delayErrors = z;
            this.maxConcurrency = i;
        }

        public static boolean checkTerminate(boolean z, c4l<?> c4lVar) {
            if (z) {
                return c4lVar == null || c4lVar.isEmpty();
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.set.dispose();
            this.errors.tryTerminateAndReport();
        }

        public void clear() {
            c4l<R> c4lVar = this.queue.get();
            if (c4lVar != null) {
                c4lVar.clear();
            }
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void drainLoop() {
            itl<? super R> itlVar = this.downstream;
            AtomicInteger atomicInteger = this.active;
            AtomicReference<c4l<R>> atomicReference = this.queue;
            int iAddAndGet = 1;
            do {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        break;
                    }
                    if (this.cancelled) {
                        clear();
                        return;
                    }
                    if (!this.delayErrors && this.errors.get() != null) {
                        clear();
                        this.errors.tryTerminateConsumer(itlVar);
                        return;
                    }
                    boolean z = atomicInteger.get() == 0;
                    c4l<R> c4lVar = atomicReference.get();
                    R.bool boolVarPoll = c4lVar != null ? c4lVar.poll() : null;
                    boolean z2 = boolVarPoll == null;
                    if (z && z2) {
                        this.errors.tryTerminateConsumer(itlVar);
                        return;
                    } else {
                        if (z2) {
                            break;
                        }
                        itlVar.onNext(boolVarPoll);
                        j2++;
                    }
                }
                if (j2 == j) {
                    if (this.cancelled) {
                        clear();
                        return;
                    }
                    if (!this.delayErrors && this.errors.get() != null) {
                        clear();
                        this.errors.tryTerminateConsumer(itlVar);
                        return;
                    }
                    boolean z3 = atomicInteger.get() == 0;
                    c4l<R> c4lVar2 = atomicReference.get();
                    boolean z4 = c4lVar2 == null || c4lVar2.isEmpty();
                    if (z3 && z4) {
                        this.errors.tryTerminateConsumer(itlVar);
                        return;
                    }
                }
                if (j2 != 0) {
                    b01.e(this.requested, j2);
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(j2);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public c4l<R> getOrCreateQueue() {
            c4l<R> c4lVar = this.queue.get();
            if (c4lVar != null) {
                return c4lVar;
            }
            c4l<R> c4lVar2 = new c4l<>(f28.a());
            return qxe.a(this.queue, null, c4lVar2) ? c4lVar2 : this.queue.get();
        }

        public void innerComplete(FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver) {
            this.set.b(innerObserver);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    if (checkTerminate(this.active.decrementAndGet() == 0, this.queue.get())) {
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(1L);
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    drainLoop();
                    return;
                }
            }
            this.active.decrementAndGet();
            if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.upstream.request(1L);
            }
            drain();
        }

        public void innerError(FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, Throwable th) {
            this.set.b(innerObserver);
            if (this.errors.tryAddThrowableOrReport(th)) {
                if (!this.delayErrors) {
                    this.upstream.cancel();
                    this.set.dispose();
                } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(1L);
                }
                this.active.decrementAndGet();
                drain();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void innerSuccess(FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, R r) {
            this.set.b(innerObserver);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z = this.active.decrementAndGet() == 0;
                    if (this.requested.get() != 0) {
                        this.downstream.onNext(r);
                        if (checkTerminate(z, this.queue.get())) {
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        } else {
                            b01.e(this.requested, 1L);
                            if (this.maxConcurrency != Integer.MAX_VALUE) {
                                this.upstream.request(1L);
                            }
                        }
                    } else {
                        c4l<R> orCreateQueue = getOrCreateQueue();
                        synchronized (orCreateQueue) {
                            orCreateQueue.offer(r);
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    c4l<R> orCreateQueue2 = getOrCreateQueue();
                    synchronized (orCreateQueue2) {
                        orCreateQueue2.offer(r);
                    }
                    this.active.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            drainLoop();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            this.active.decrementAndGet();
            drain();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            this.active.decrementAndGet();
            if (this.errors.tryAddThrowableOrReport(th)) {
                if (!this.delayErrors) {
                    this.set.dispose();
                }
                drain();
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(T t) {
            try {
                ljb<? extends R> ljbVarApply = this.mapper.apply(t);
                Objects.requireNonNull(ljbVarApply, "The mapper returned a null MaybeSource");
                ljb<? extends R> ljbVar = ljbVarApply;
                this.active.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.cancelled || !this.set.a(innerObserver)) {
                    return;
                }
                ljbVar.a(innerObserver);
            } catch (Throwable th) {
                u17.b(th);
                this.upstream.cancel();
                onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
                this.upstream = ktlVar;
                this.downstream.onSubscribe(this);
                int i = this.maxConcurrency;
                if (i == Integer.MAX_VALUE) {
                    ktlVar.request(Long.MAX_VALUE);
                } else {
                    ktlVar.request(i);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                b01.a(this.requested, j);
                drain();
            }
        }
    }

    public FlowableFlatMapMaybe(f28<T> f28Var, g98<? super T, ? extends ljb<? extends R>> g98Var, boolean z, int i) {
        super(f28Var);
        this.k = g98Var;
        this.l = z;
        this.m = i;
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super R> itlVar) {
        this.j.w(new FlatMapMaybeSubscriber(itlVar, this.k, this.l, this.m));
    }
}
