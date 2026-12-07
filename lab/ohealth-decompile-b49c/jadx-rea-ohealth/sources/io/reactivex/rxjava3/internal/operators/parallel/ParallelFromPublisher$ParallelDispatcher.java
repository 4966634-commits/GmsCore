package io.reactivex.rxjava3.internal.operators.parallel;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.h6f;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.queue.SpscArrayQueue;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes12.dex */
final class ParallelFromPublisher$ParallelDispatcher<T> extends AtomicInteger implements v28<T> {
    private static final long serialVersionUID = -4470634016609963609L;
    volatile boolean cancelled;
    volatile boolean done;
    final long[] emissions;
    Throwable error;
    int index;
    final int limit;
    final int prefetch;
    int produced;
    sji<T> queue;
    final AtomicLongArray requests;
    int sourceMode;
    final AtomicInteger subscriberCount = new AtomicInteger();
    final itl<? super T>[] subscribers;
    ktl upstream;

    public final class a implements ktl {
        public final int i;
        public final int j;

        public a(int i, int i2) {
            this.i = i;
            this.j = i2;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            if (ParallelFromPublisher$ParallelDispatcher.this.requests.compareAndSet(this.i + this.j, 0L, 1L)) {
                ParallelFromPublisher$ParallelDispatcher parallelFromPublisher$ParallelDispatcher = ParallelFromPublisher$ParallelDispatcher.this;
                int i = this.j;
                parallelFromPublisher$ParallelDispatcher.cancel(i + i);
            }
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
            long j2;
            if (SubscriptionHelper.validate(j)) {
                AtomicLongArray atomicLongArray = ParallelFromPublisher$ParallelDispatcher.this.requests;
                do {
                    j2 = atomicLongArray.get(this.i);
                    if (j2 == Long.MAX_VALUE) {
                        return;
                    }
                } while (!atomicLongArray.compareAndSet(this.i, j2, b01.c(j2, j)));
                if (ParallelFromPublisher$ParallelDispatcher.this.subscriberCount.get() == this.j) {
                    ParallelFromPublisher$ParallelDispatcher.this.drain();
                }
            }
        }
    }

    public ParallelFromPublisher$ParallelDispatcher(itl<? super T>[] itlVarArr, int i) {
        this.subscribers = itlVarArr;
        this.prefetch = i;
        this.limit = i - (i >> 2);
        int length = itlVarArr.length;
        int i2 = length + length;
        AtomicLongArray atomicLongArray = new AtomicLongArray(i2 + 1);
        this.requests = atomicLongArray;
        atomicLongArray.lazySet(i2, length);
        this.emissions = new long[length];
    }

    public void cancel(int i) {
        if (this.requests.decrementAndGet(i) == 0) {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        if (this.sourceMode == 1) {
            drainSync();
        } else {
            drainAsync();
        }
    }

    public void drainAsync() {
        Throwable th;
        sji<T> sjiVar = this.queue;
        itl<? super T>[] itlVarArr = this.subscribers;
        AtomicLongArray atomicLongArray = this.requests;
        long[] jArr = this.emissions;
        int length = jArr.length;
        int i = this.index;
        int i2 = this.produced;
        int iAddAndGet = 1;
        while (true) {
            int i3 = 0;
            int i4 = 0;
            while (!this.cancelled) {
                boolean z = this.done;
                if (z && (th = this.error) != null) {
                    sjiVar.clear();
                    int length2 = itlVarArr.length;
                    while (i3 < length2) {
                        itlVarArr[i3].onError(th);
                        i3++;
                    }
                    return;
                }
                boolean zIsEmpty = sjiVar.isEmpty();
                if (z && zIsEmpty) {
                    int length3 = itlVarArr.length;
                    while (i3 < length3) {
                        itlVarArr[i3].onComplete();
                        i3++;
                    }
                    return;
                }
                if (!zIsEmpty) {
                    long j = atomicLongArray.get(i);
                    long j2 = jArr[i];
                    if (j == j2 || atomicLongArray.get(length + i) != 0) {
                        i4++;
                    } else {
                        try {
                            T tPoll = sjiVar.poll();
                            if (tPoll != null) {
                                itlVarArr[i].onNext(tPoll);
                                jArr[i] = j2 + 1;
                                i2++;
                                if (i2 == this.limit) {
                                    this.upstream.request(i2);
                                    i2 = 0;
                                }
                                i4 = 0;
                            }
                        } catch (Throwable th2) {
                            u17.b(th2);
                            this.upstream.cancel();
                            int length4 = itlVarArr.length;
                            while (i3 < length4) {
                                itlVarArr[i3].onError(th2);
                                i3++;
                            }
                            return;
                        }
                    }
                    i++;
                    if (i == length) {
                        i = 0;
                    }
                    if (i4 == length) {
                    }
                }
                int i5 = get();
                if (i5 == iAddAndGet) {
                    this.index = i;
                    this.produced = i2;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i5;
                }
            }
            sjiVar.clear();
            return;
        }
    }

    public void drainSync() {
        sji<T> sjiVar = this.queue;
        itl<? super T>[] itlVarArr = this.subscribers;
        AtomicLongArray atomicLongArray = this.requests;
        long[] jArr = this.emissions;
        int length = jArr.length;
        int i = this.index;
        int iAddAndGet = 1;
        while (true) {
            int i2 = 0;
            int i3 = 0;
            while (!this.cancelled) {
                if (sjiVar.isEmpty()) {
                    int length2 = itlVarArr.length;
                    while (i2 < length2) {
                        itlVarArr[i2].onComplete();
                        i2++;
                    }
                    return;
                }
                long j = atomicLongArray.get(i);
                long j2 = jArr[i];
                if (j == j2 || atomicLongArray.get(length + i) != 0) {
                    i3++;
                } else {
                    try {
                        T tPoll = sjiVar.poll();
                        if (tPoll == null) {
                            int length3 = itlVarArr.length;
                            while (i2 < length3) {
                                itlVarArr[i2].onComplete();
                                i2++;
                            }
                            return;
                        }
                        itlVarArr[i].onNext(tPoll);
                        jArr[i] = j2 + 1;
                        i3 = 0;
                    } catch (Throwable th) {
                        u17.b(th);
                        this.upstream.cancel();
                        int length4 = itlVarArr.length;
                        while (i2 < length4) {
                            itlVarArr[i2].onError(th);
                            i2++;
                        }
                        return;
                    }
                }
                i++;
                if (i == length) {
                    i = 0;
                }
                if (i3 == length) {
                    int i4 = get();
                    if (i4 == iAddAndGet) {
                        this.index = i;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i4;
                    }
                }
            }
            sjiVar.clear();
            return;
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.sourceMode != 0 || this.queue.offer(t)) {
            drain();
        } else {
            this.upstream.cancel();
            onError(new MissingBackpressureException("Queue is full?"));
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
                    this.done = true;
                    setupSubscribers();
                    drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = h6fVar;
                    setupSubscribers();
                    ktlVar.request(this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            setupSubscribers();
            ktlVar.request(this.prefetch);
        }
    }

    public void setupSubscribers() {
        itl<? super T>[] itlVarArr = this.subscribers;
        int length = itlVarArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            this.subscriberCount.lazySet(i2);
            itlVarArr[i].onSubscribe(new a(i, length));
            i = i2;
        }
    }
}
