package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gxl;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableBufferBoundary$BufferBoundarySubscriber<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements v28<T>, ktl {
    private static final long serialVersionUID = -8466418554264089604L;
    final g98<? super Open, ? extends j4f<? extends Close>> bufferClose;
    final j4f<? extends Open> bufferOpen;
    final gxl<C> bufferSupplier;
    volatile boolean cancelled;
    volatile boolean done;
    final itl<? super C> downstream;
    long emitted;
    long index;
    final c4l<C> queue = new c4l<>(f28.a());
    final kq3 subscribers = new kq3();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<ktl> upstream = new AtomicReference<>();
    Map<Long, C> buffers = new LinkedHashMap();
    final AtomicThrowable errors = new AtomicThrowable();

    public static final class BufferOpenSubscriber<Open> extends AtomicReference<ktl> implements v28<Open>, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = -8498650778633225126L;
        final FlowableBufferBoundary$BufferBoundarySubscriber<?, ?, Open, ?> parent;

        public BufferOpenSubscriber(FlowableBufferBoundary$BufferBoundarySubscriber<?, ?, Open, ?> flowableBufferBoundary$BufferBoundarySubscriber) {
            this.parent = flowableBufferBoundary$BufferBoundarySubscriber;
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
            lazySet(SubscriptionHelper.CANCELLED);
            this.parent.openComplete(this);
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            lazySet(SubscriptionHelper.CANCELLED);
            this.parent.boundaryError(this, th);
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(Open open) {
            this.parent.open(open);
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            SubscriptionHelper.setOnce(this, ktlVar, Long.MAX_VALUE);
        }
    }

    public FlowableBufferBoundary$BufferBoundarySubscriber(itl<? super C> itlVar, j4f<? extends Open> j4fVar, g98<? super Open, ? extends j4f<? extends Close>> g98Var, gxl<C> gxlVar) {
        this.downstream = itlVar;
        this.bufferSupplier = gxlVar;
        this.bufferOpen = j4fVar;
        this.bufferClose = g98Var;
    }

    public void boundaryError(io.reactivex.rxjava3.disposables.a aVar, Throwable th) {
        SubscriptionHelper.cancel(this.upstream);
        this.subscribers.b(aVar);
        onError(th);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (SubscriptionHelper.cancel(this.upstream)) {
            this.cancelled = true;
            this.subscribers.dispose();
            synchronized (this) {
                this.buffers = null;
            }
            if (getAndIncrement() != 0) {
                this.queue.clear();
            }
        }
    }

    public void close(FlowableBufferBoundary$BufferCloseSubscriber<T, C> flowableBufferBoundary$BufferCloseSubscriber, long j) {
        boolean z;
        this.subscribers.b(flowableBufferBoundary$BufferCloseSubscriber);
        if (this.subscribers.f() == 0) {
            SubscriptionHelper.cancel(this.upstream);
            z = true;
        } else {
            z = false;
        }
        synchronized (this) {
            try {
                Map<Long, C> map = this.buffers;
                if (map == null) {
                    return;
                }
                this.queue.offer(map.remove(Long.valueOf(j)));
                if (z) {
                    this.done = true;
                }
                drain();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        long j = this.emitted;
        itl<? super C> itlVar = this.downstream;
        c4l<C> c4lVar = this.queue;
        int iAddAndGet = 1;
        do {
            long j2 = this.requested.get();
            while (j != j2) {
                if (this.cancelled) {
                    c4lVar.clear();
                    return;
                }
                boolean z = this.done;
                if (z && this.errors.get() != null) {
                    c4lVar.clear();
                    this.errors.tryTerminateConsumer(itlVar);
                    return;
                }
                C cPoll = c4lVar.poll();
                boolean z2 = cPoll == null;
                if (z && z2) {
                    itlVar.onComplete();
                    return;
                } else {
                    if (z2) {
                        break;
                    }
                    itlVar.onNext(cPoll);
                    j++;
                }
            }
            if (j == j2) {
                if (this.cancelled) {
                    c4lVar.clear();
                    return;
                }
                if (this.done) {
                    if (this.errors.get() != null) {
                        c4lVar.clear();
                        this.errors.tryTerminateConsumer(itlVar);
                        return;
                    } else if (c4lVar.isEmpty()) {
                        itlVar.onComplete();
                        return;
                    }
                }
            }
            this.emitted = j;
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.subscribers.dispose();
        synchronized (this) {
            try {
                Map<Long, C> map = this.buffers;
                if (map == null) {
                    return;
                }
                Iterator<C> it = map.values().iterator();
                while (it.hasNext()) {
                    this.queue.offer(it.next());
                }
                this.buffers = null;
                this.done = true;
                drain();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.subscribers.dispose();
            synchronized (this) {
                this.buffers = null;
            }
            this.done = true;
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        synchronized (this) {
            try {
                Map<Long, C> map = this.buffers;
                if (map == null) {
                    return;
                }
                Iterator<C> it = map.values().iterator();
                while (it.hasNext()) {
                    it.next().add(t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.setOnce(this.upstream, ktlVar)) {
            BufferOpenSubscriber bufferOpenSubscriber = new BufferOpenSubscriber(this);
            this.subscribers.a(bufferOpenSubscriber);
            this.bufferOpen.subscribe(bufferOpenSubscriber);
            ktlVar.request(Long.MAX_VALUE);
        }
    }

    public void open(Open open) {
        try {
            C c = this.bufferSupplier.get();
            Objects.requireNonNull(c, "The bufferSupplier returned a null Collection");
            C c2 = c;
            j4f<? extends Close> j4fVarApply = this.bufferClose.apply(open);
            Objects.requireNonNull(j4fVarApply, "The bufferClose returned a null Publisher");
            j4f<? extends Close> j4fVar = j4fVarApply;
            long j = this.index;
            this.index = 1 + j;
            synchronized (this) {
                try {
                    Map<Long, C> map = this.buffers;
                    if (map == null) {
                        return;
                    }
                    map.put(Long.valueOf(j), c2);
                    FlowableBufferBoundary$BufferCloseSubscriber flowableBufferBoundary$BufferCloseSubscriber = new FlowableBufferBoundary$BufferCloseSubscriber(this, j);
                    this.subscribers.a(flowableBufferBoundary$BufferCloseSubscriber);
                    j4fVar.subscribe(flowableBufferBoundary$BufferCloseSubscriber);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            u17.b(th2);
            SubscriptionHelper.cancel(this.upstream);
            onError(th2);
        }
    }

    public void openComplete(BufferOpenSubscriber<Open> bufferOpenSubscriber) {
        this.subscribers.b(bufferOpenSubscriber);
        if (this.subscribers.f() == 0) {
            SubscriptionHelper.cancel(this.upstream);
            this.done = true;
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        b01.a(this.requested, j);
        drain();
    }
}
