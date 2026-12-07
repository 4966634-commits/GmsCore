package io.reactivex.rxjava3.internal.jdk8;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.bh6;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.h6f;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.queue.SpscArrayQueue;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

/* loaded from: classes12.dex */
final class FlowableFlatMapStream$FlatMapStreamSubscriber<T, R> extends AtomicInteger implements v28<T>, ktl {
    private static final long serialVersionUID = -5127032662980523968L;
    volatile boolean cancelled;
    int consumed;
    AutoCloseable currentCloseable;
    Iterator<? extends R> currentIterator;
    final itl<? super R> downstream;
    long emitted;
    final g98<? super T, ? extends Stream<? extends R>> mapper;
    final int prefetch;
    sji<T> queue;
    int sourceMode;
    ktl upstream;
    volatile boolean upstreamDone;
    final AtomicLong requested = new AtomicLong();
    final AtomicThrowable error = new AtomicThrowable();

    public FlowableFlatMapStream$FlatMapStreamSubscriber(itl<? super R> itlVar, g98<? super T, ? extends Stream<? extends R>> g98Var, int i) {
        this.downstream = itlVar;
        this.mapper = g98Var;
        this.prefetch = i;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        drain();
    }

    public void clearCurrentRethrowCloseError() throws Exception {
        this.currentIterator = null;
        AutoCloseable autoCloseable = this.currentCloseable;
        this.currentCloseable = null;
        if (autoCloseable != null) {
            bh6.a(autoCloseable);
        }
    }

    public void clearCurrentSuppressCloseError() {
        try {
            clearCurrentRethrowCloseError();
        } catch (Throwable th) {
            u17.b(th);
            gfh.u(th);
        }
    }

    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        itl<? super R> itlVar = this.downstream;
        sji<T> sjiVar = this.queue;
        AtomicThrowable atomicThrowable = this.error;
        Iterator<? extends R> it = this.currentIterator;
        long j = this.requested.get();
        long j2 = this.emitted;
        int i = this.prefetch;
        int i2 = i - (i >> 2);
        int i3 = 0;
        ?? r12 = 1;
        boolean z = this.sourceMode != 1;
        long j3 = j2;
        int iAddAndGet = 1;
        long j4 = j;
        Iterator<? extends R> it2 = it;
        while (true) {
            if (this.cancelled) {
                sjiVar.clear();
                clearCurrentSuppressCloseError();
            } else {
                boolean z2 = this.upstreamDone;
                if (atomicThrowable.get() != null) {
                    itlVar.onError(atomicThrowable.get());
                    this.cancelled = r12;
                } else if (it2 == null) {
                    try {
                        T tPoll = sjiVar.poll();
                        int i4 = tPoll == null ? r12 : i3;
                        if (z2 && i4 != 0) {
                            itlVar.onComplete();
                            this.cancelled = r12;
                        } else if (i4 == 0) {
                            if (z) {
                                int i5 = this.consumed + r12;
                                this.consumed = i5;
                                if (i5 == i2) {
                                    this.consumed = i3;
                                    this.upstream.request(i2);
                                }
                            }
                            try {
                                Stream<? extends R> streamApply = this.mapper.apply(tPoll);
                                Objects.requireNonNull(streamApply, "The mapper returned a null Stream");
                                Stream<? extends R> stream = streamApply;
                                it2 = stream.iterator();
                                if (it2.hasNext()) {
                                    this.currentIterator = it2;
                                    this.currentCloseable = stream;
                                } else {
                                    it2 = null;
                                }
                            } catch (Throwable th) {
                                u17.b(th);
                                trySignalError(itlVar, th);
                            }
                        }
                        if (it2 == null && j3 != j4) {
                            try {
                                R next = it2.next();
                                Objects.requireNonNull(next, "The Stream.Iterator returned a null value");
                                if (!this.cancelled) {
                                    itlVar.onNext(next);
                                    j3++;
                                    if (!this.cancelled) {
                                        try {
                                            if (!it2.hasNext()) {
                                                try {
                                                    clearCurrentRethrowCloseError();
                                                    it2 = null;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    it2 = null;
                                                    u17.b(th);
                                                    trySignalError(itlVar, th);
                                                    i3 = 0;
                                                    r12 = 1;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                u17.b(th4);
                                trySignalError(itlVar, th4);
                            }
                        }
                    } catch (Throwable th5) {
                        u17.b(th5);
                        trySignalError(itlVar, th5);
                    }
                } else if (it2 == null) {
                }
                i3 = 0;
                r12 = 1;
            }
            this.emitted = j3;
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            j4 = this.requested.get();
            i3 = 0;
            r12 = 1;
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.upstreamDone = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (!this.error.compareAndSet(null, th)) {
            gfh.u(th);
        } else {
            this.upstreamDone = true;
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.sourceMode == 2 || this.queue.offer(t)) {
            drain();
        } else {
            this.upstream.cancel();
            onError(new MissingBackpressureException("Queue full?!"));
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            if (ktlVar instanceof h6f) {
                h6f h6fVar = (h6f) ktlVar;
                int iRequestFusion = h6fVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = h6fVar;
                    this.upstreamDone = true;
                    this.downstream.onSubscribe(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = h6fVar;
                    this.downstream.onSubscribe(this);
                    ktlVar.request(this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            this.downstream.onSubscribe(this);
            ktlVar.request(this.prefetch);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.a(this.requested, j);
            drain();
        }
    }

    public void trySignalError(itl<?> itlVar, Throwable th) {
        if (!this.error.compareAndSet(null, th)) {
            gfh.u(th);
            return;
        }
        this.upstream.cancel();
        this.cancelled = true;
        itlVar.onError(th);
    }
}
