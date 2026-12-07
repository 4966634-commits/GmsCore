package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.gxl;
import com.oplus.aiunit.vision.h6f;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.pji;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.t28;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.x7;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.queue.SpscArrayQueue;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class FlowableFlatMap<T, U> extends x7<T, U> {
    public final g98<? super T, ? extends j4f<? extends U>> k;
    public final boolean l;
    public final int m;
    public final int n;

    public static final class InnerSubscriber<T, U> extends AtomicReference<ktl> implements v28<U>, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = -4606175640614850599L;
        final int bufferSize;
        volatile boolean done;
        int fusionMode;
        final long id;
        final int limit;
        final MergeSubscriber<T, U> parent;
        long produced;
        volatile sji<U> queue;

        public InnerSubscriber(MergeSubscriber<T, U> mergeSubscriber, int i, long j) {
            this.id = j;
            this.parent = mergeSubscriber;
            this.bufferSize = i;
            this.limit = i >> 2;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            lazySet(SubscriptionHelper.CANCELLED);
            this.parent.innerError(this, th);
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(U u) {
            if (this.fusionMode != 2) {
                this.parent.tryEmit(u, this);
            } else {
                this.parent.drain();
            }
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.setOnce(this, ktlVar)) {
                if (ktlVar instanceof h6f) {
                    h6f h6fVar = (h6f) ktlVar;
                    int iRequestFusion = h6fVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.fusionMode = iRequestFusion;
                        this.queue = h6fVar;
                        this.done = true;
                        this.parent.drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.fusionMode = iRequestFusion;
                        this.queue = h6fVar;
                    }
                }
                ktlVar.request(this.bufferSize);
            }
        }

        public void requestMore(long j) {
            if (this.fusionMode != 1) {
                long j2 = this.produced + j;
                if (j2 < this.limit) {
                    this.produced = j2;
                } else {
                    this.produced = 0L;
                    get().request(j2);
                }
            }
        }
    }

    public static final class MergeSubscriber<T, U> extends AtomicInteger implements v28<T>, ktl {
        private static final long serialVersionUID = -2117620485640801370L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final itl<? super U> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        long lastId;
        int lastIndex;
        final g98<? super T, ? extends j4f<? extends U>> mapper;
        final int maxConcurrency;
        volatile pji<U> queue;
        final AtomicLong requested;
        int scalarEmitted;
        final int scalarLimit;
        final AtomicReference<InnerSubscriber<?, ?>[]> subscribers;
        long uniqueId;
        ktl upstream;
        static final InnerSubscriber<?, ?>[] EMPTY = new InnerSubscriber[0];
        static final InnerSubscriber<?, ?>[] CANCELLED = new InnerSubscriber[0];

        public MergeSubscriber(itl<? super U> itlVar, g98<? super T, ? extends j4f<? extends U>> g98Var, boolean z, int i, int i2) {
            AtomicReference<InnerSubscriber<?, ?>[]> atomicReference = new AtomicReference<>();
            this.subscribers = atomicReference;
            this.requested = new AtomicLong();
            this.downstream = itlVar;
            this.mapper = g98Var;
            this.delayErrors = z;
            this.maxConcurrency = i;
            this.bufferSize = i2;
            this.scalarLimit = Math.max(1, i >> 1);
            atomicReference.lazySet(EMPTY);
        }

        public boolean addInner(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.subscribers.get();
                if (innerSubscriberArr == CANCELLED) {
                    innerSubscriber.dispose();
                    return false;
                }
                int length = innerSubscriberArr.length;
                innerSubscriberArr2 = new InnerSubscriber[length + 1];
                System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                innerSubscriberArr2[length] = innerSubscriber;
            } while (!qxe.a(this.subscribers, innerSubscriberArr, innerSubscriberArr2));
            return true;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            pji<U> pjiVar;
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            disposeAll();
            if (getAndIncrement() != 0 || (pjiVar = this.queue) == null) {
                return;
            }
            pjiVar.clear();
        }

        public boolean checkTerminate() {
            if (this.cancelled) {
                clearScalarQueue();
                return true;
            }
            if (this.delayErrors || this.errors.get() == null) {
                return false;
            }
            clearScalarQueue();
            this.errors.tryTerminateConsumer(this.downstream);
            return true;
        }

        public void clearScalarQueue() {
            pji<U> pjiVar = this.queue;
            if (pjiVar != null) {
                pjiVar.clear();
            }
        }

        public void disposeAll() {
            AtomicReference<InnerSubscriber<?, ?>[]> atomicReference = this.subscribers;
            InnerSubscriber<?, ?>[] innerSubscriberArr = CANCELLED;
            InnerSubscriber<?, ?>[] andSet = atomicReference.getAndSet(innerSubscriberArr);
            if (andSet != innerSubscriberArr) {
                for (InnerSubscriber<?, ?> innerSubscriber : andSet) {
                    innerSubscriber.dispose();
                }
                this.errors.tryTerminateAndReport();
            }
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:141:0x0175 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00bb  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drainLoop() {
            boolean z;
            long j;
            int i;
            long j2;
            boolean z2;
            int i2;
            InnerSubscriber<T, U>[] innerSubscriberArr;
            int i3;
            int i4;
            long jAddAndGet;
            itl<? super U> itlVar = this.downstream;
            int iAddAndGet = 1;
            while (!checkTerminate()) {
                pji<U> pjiVar = this.queue;
                long jAddAndGet2 = this.requested.get();
                boolean z3 = jAddAndGet2 == Long.MAX_VALUE;
                if (pjiVar != null) {
                    long j3 = 0;
                    j = 0;
                    while (true) {
                        if (jAddAndGet2 == 0) {
                            z = true;
                            break;
                        }
                        z = true;
                        U uPoll = pjiVar.poll();
                        if (checkTerminate()) {
                            return;
                        }
                        if (uPoll == null) {
                            break;
                        }
                        itlVar.onNext(uPoll);
                        j++;
                        j3++;
                        jAddAndGet2--;
                    }
                    if (j3 != 0) {
                        jAddAndGet2 = z3 ? Long.MAX_VALUE : this.requested.addAndGet(-j3);
                    }
                } else {
                    z = true;
                    j = 0;
                }
                boolean z4 = this.done;
                pji<U> pjiVar2 = this.queue;
                InnerSubscriber<?, ?>[] innerSubscriberArr2 = this.subscribers.get();
                int length = innerSubscriberArr2.length;
                if (z4 && ((pjiVar2 == null || pjiVar2.isEmpty()) && length == 0)) {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                if (length != 0) {
                    long j4 = this.lastId;
                    int i5 = this.lastIndex;
                    if (length > i5) {
                        j2 = 0;
                        if (innerSubscriberArr2[i5].id != j4) {
                        }
                        long j5 = jAddAndGet2;
                        i2 = 0;
                        int i6 = i5;
                        boolean z5 = false;
                        while (true) {
                            if (i2 < length) {
                                i = iAddAndGet;
                                innerSubscriberArr = innerSubscriberArr2;
                                break;
                            }
                            if (checkTerminate()) {
                                return;
                            }
                            InnerSubscriber<T, U> innerSubscriber = innerSubscriberArr2[i6];
                            U uPoll2 = null;
                            while (true) {
                                sji<U> sjiVar = innerSubscriber.queue;
                                if (sjiVar == null) {
                                    i = iAddAndGet;
                                    i3 = i2;
                                    innerSubscriberArr = innerSubscriberArr2;
                                    break;
                                }
                                i = iAddAndGet;
                                long j6 = j2;
                                while (j5 != j2) {
                                    if (checkTerminate()) {
                                        return;
                                    }
                                    try {
                                        uPoll2 = sjiVar.poll();
                                        if (uPoll2 == null) {
                                            break;
                                        }
                                        itlVar.onNext(uPoll2);
                                        j5--;
                                        j6++;
                                    } catch (Throwable th) {
                                        u17.b(th);
                                        innerSubscriber.dispose();
                                        this.errors.tryAddThrowableOrReport(th);
                                        if (!this.delayErrors) {
                                            this.upstream.cancel();
                                        }
                                        if (checkTerminate()) {
                                            return;
                                        }
                                        removeInner(innerSubscriber);
                                        i4 = i2 + 1;
                                        innerSubscriberArr = innerSubscriberArr2;
                                        z5 = z;
                                    }
                                }
                                if (j6 != j2) {
                                    if (z3) {
                                        i3 = i2;
                                        innerSubscriberArr = innerSubscriberArr2;
                                        jAddAndGet = Long.MAX_VALUE;
                                    } else {
                                        i3 = i2;
                                        innerSubscriberArr = innerSubscriberArr2;
                                        jAddAndGet = this.requested.addAndGet(-j6);
                                    }
                                    innerSubscriber.requestMore(j6);
                                    j5 = jAddAndGet;
                                } else {
                                    i3 = i2;
                                    innerSubscriberArr = innerSubscriberArr2;
                                }
                                if (j5 == j2 || uPoll2 == null) {
                                    break;
                                }
                                innerSubscriberArr2 = innerSubscriberArr;
                                iAddAndGet = i;
                                i2 = i3;
                            }
                            boolean z6 = innerSubscriber.done;
                            sji<U> sjiVar2 = innerSubscriber.queue;
                            if (z6 && (sjiVar2 == null || sjiVar2.isEmpty())) {
                                removeInner(innerSubscriber);
                                if (checkTerminate()) {
                                    return;
                                }
                                j++;
                                z5 = z;
                            }
                            if (j5 == j2) {
                                break;
                            }
                            i6++;
                            i4 = i3;
                            if (i6 == length) {
                                i6 = 0;
                            }
                            i2 = i4 + 1;
                            innerSubscriberArr2 = innerSubscriberArr;
                            iAddAndGet = i;
                        }
                        z2 = z5;
                        this.lastIndex = i6;
                        this.lastId = innerSubscriberArr[i6].id;
                    } else {
                        j2 = 0;
                    }
                    if (length <= i5) {
                        i5 = 0;
                    }
                    for (int i7 = 0; i7 < length && innerSubscriberArr2[i5].id != j4; i7++) {
                        i5++;
                        if (i5 == length) {
                            i5 = 0;
                        }
                    }
                    this.lastIndex = i5;
                    this.lastId = innerSubscriberArr2[i5].id;
                    long j52 = jAddAndGet2;
                    i2 = 0;
                    int i62 = i5;
                    boolean z52 = false;
                    while (true) {
                        if (i2 < length) {
                        }
                        i2 = i4 + 1;
                        innerSubscriberArr2 = innerSubscriberArr;
                        iAddAndGet = i;
                    }
                    z2 = z52;
                    this.lastIndex = i62;
                    this.lastId = innerSubscriberArr[i62].id;
                } else {
                    i = iAddAndGet;
                    j2 = 0;
                    z2 = false;
                }
                long j7 = j;
                if (j7 != j2 && !this.cancelled) {
                    this.upstream.request(j7);
                }
                if (z2) {
                    iAddAndGet = i;
                } else {
                    iAddAndGet = addAndGet(-i);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        public sji<U> getMainQueue() {
            pji<U> c4lVar = this.queue;
            if (c4lVar == null) {
                c4lVar = this.maxConcurrency == Integer.MAX_VALUE ? new c4l<>(this.bufferSize) : new SpscArrayQueue<>(this.maxConcurrency);
                this.queue = c4lVar;
            }
            return c4lVar;
        }

        public void innerError(InnerSubscriber<T, U> innerSubscriber, Throwable th) {
            if (this.errors.tryAddThrowableOrReport(th)) {
                innerSubscriber.done = true;
                if (!this.delayErrors) {
                    this.upstream.cancel();
                    for (InnerSubscriber<?, ?> innerSubscriber2 : this.subscribers.getAndSet(CANCELLED)) {
                        innerSubscriber2.dispose();
                    }
                }
                drain();
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            if (this.done) {
                gfh.u(th);
                return;
            }
            if (this.errors.tryAddThrowableOrReport(th)) {
                this.done = true;
                if (!this.delayErrors) {
                    for (InnerSubscriber<?, ?> innerSubscriber : this.subscribers.getAndSet(CANCELLED)) {
                        innerSubscriber.dispose();
                    }
                }
                drain();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.itl
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            try {
                j4f<? extends U> j4fVarApply = this.mapper.apply(t);
                Objects.requireNonNull(j4fVarApply, "The mapper returned a null Publisher");
                j4f<? extends U> j4fVar = j4fVarApply;
                if (!(j4fVar instanceof gxl)) {
                    int i = this.bufferSize;
                    long j = this.uniqueId;
                    this.uniqueId = 1 + j;
                    InnerSubscriber innerSubscriber = new InnerSubscriber(this, i, j);
                    if (addInner(innerSubscriber)) {
                        j4fVar.subscribe(innerSubscriber);
                        return;
                    }
                    return;
                }
                try {
                    Object obj = ((gxl) j4fVar).get();
                    if (obj != null) {
                        tryEmitScalar(obj);
                        return;
                    }
                    if (this.maxConcurrency == Integer.MAX_VALUE || this.cancelled) {
                        return;
                    }
                    int i2 = this.scalarEmitted + 1;
                    this.scalarEmitted = i2;
                    int i3 = this.scalarLimit;
                    if (i2 == i3) {
                        this.scalarEmitted = 0;
                        this.upstream.request(i3);
                    }
                } catch (Throwable th) {
                    u17.b(th);
                    this.errors.tryAddThrowableOrReport(th);
                    drain();
                }
            } catch (Throwable th2) {
                u17.b(th2);
                this.upstream.cancel();
                onError(th2);
            }
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
                this.upstream = ktlVar;
                this.downstream.onSubscribe(this);
                if (this.cancelled) {
                    return;
                }
                int i = this.maxConcurrency;
                if (i == Integer.MAX_VALUE) {
                    ktlVar.request(Long.MAX_VALUE);
                } else {
                    ktlVar.request(i);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void removeInner(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber<?, ?>[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.subscribers.get();
                int length = innerSubscriberArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (innerSubscriberArr[i] == innerSubscriber) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriberArr2 = EMPTY;
                } else {
                    InnerSubscriber<?, ?>[] innerSubscriberArr3 = new InnerSubscriber[length - 1];
                    System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr3, 0, i);
                    System.arraycopy(innerSubscriberArr, i + 1, innerSubscriberArr3, i, (length - i) - 1);
                    innerSubscriberArr2 = innerSubscriberArr3;
                }
            } while (!qxe.a(this.subscribers, innerSubscriberArr, innerSubscriberArr2));
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                b01.a(this.requested, j);
                drain();
            }
        }

        public void tryEmit(U u, InnerSubscriber<T, U> innerSubscriber) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j = this.requested.get();
                sji spscArrayQueue = innerSubscriber.queue;
                if (j == 0 || !(spscArrayQueue == null || spscArrayQueue.isEmpty())) {
                    if (spscArrayQueue == null) {
                        spscArrayQueue = new SpscArrayQueue(this.bufferSize);
                        innerSubscriber.queue = spscArrayQueue;
                    }
                    if (!spscArrayQueue.offer(u)) {
                        onError(new MissingBackpressureException("Inner queue full?!"));
                    }
                } else {
                    this.downstream.onNext(u);
                    if (j != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    innerSubscriber.requestMore(1L);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                sji spscArrayQueue2 = innerSubscriber.queue;
                if (spscArrayQueue2 == null) {
                    spscArrayQueue2 = new SpscArrayQueue(this.bufferSize);
                    innerSubscriber.queue = spscArrayQueue2;
                }
                if (!spscArrayQueue2.offer(u)) {
                    onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                } else if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        public void tryEmitScalar(U u) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j = this.requested.get();
                sji<U> mainQueue = this.queue;
                if (j == 0 || !(mainQueue == null || mainQueue.isEmpty())) {
                    if (mainQueue == null) {
                        mainQueue = getMainQueue();
                    }
                    if (!mainQueue.offer(u)) {
                        onError(new MissingBackpressureException("Scalar queue full?!"));
                    }
                } else {
                    this.downstream.onNext(u);
                    if (j != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                        int i = this.scalarEmitted + 1;
                        this.scalarEmitted = i;
                        int i2 = this.scalarLimit;
                        if (i == i2) {
                            this.scalarEmitted = 0;
                            this.upstream.request(i2);
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!getMainQueue().offer(u)) {
                onError(new MissingBackpressureException("Scalar queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            drainLoop();
        }
    }

    public FlowableFlatMap(f28<T> f28Var, g98<? super T, ? extends j4f<? extends U>> g98Var, boolean z, int i, int i2) {
        super(f28Var);
        this.k = g98Var;
        this.l = z;
        this.m = i;
        this.n = i2;
    }

    public static <T, U> v28<T> B(itl<? super U> itlVar, g98<? super T, ? extends j4f<? extends U>> g98Var, boolean z, int i, int i2) {
        return new MergeSubscriber(itlVar, g98Var, z, i, i2);
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super U> itlVar) {
        if (t28.b(this.j, itlVar, this.k)) {
            return;
        }
        this.j.w(B(itlVar, this.k, this.l, this.m, this.n));
    }
}
