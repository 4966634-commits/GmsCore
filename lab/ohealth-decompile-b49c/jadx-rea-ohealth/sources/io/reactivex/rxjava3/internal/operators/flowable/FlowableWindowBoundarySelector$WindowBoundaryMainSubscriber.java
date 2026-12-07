package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.pji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import io.reactivex.rxjava3.processors.UnicastProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableWindowBoundarySelector$WindowBoundaryMainSubscriber<T, B, V> extends AtomicInteger implements v28<T>, ktl, Runnable {
    private static final long serialVersionUID = 8646217640096099753L;
    final int bufferSize;
    final g98<? super B, ? extends j4f<V>> closingIndicator;
    final itl<? super f28<T>> downstream;
    long emitted;
    final j4f<B> open;
    volatile boolean openDone;
    ktl upstream;
    volatile boolean upstreamCanceled;
    volatile boolean upstreamDone;
    final pji<Object> queue = new MpscLinkedQueue();
    final kq3 resources = new kq3();
    final List<UnicastProcessor<T>> windows = new ArrayList();
    final AtomicLong windowCount = new AtomicLong(1);
    final AtomicBoolean downstreamCancelled = new AtomicBoolean();
    final AtomicThrowable error = new AtomicThrowable();
    final WindowStartSubscriber<B> startSubscriber = new WindowStartSubscriber<>(this);
    final AtomicLong requested = new AtomicLong();

    public static final class WindowStartSubscriber<B> extends AtomicReference<ktl> implements v28<B> {
        private static final long serialVersionUID = -3326496781427702834L;
        final FlowableWindowBoundarySelector$WindowBoundaryMainSubscriber<?, B, ?> parent;

        public WindowStartSubscriber(FlowableWindowBoundarySelector$WindowBoundaryMainSubscriber<?, B, ?> flowableWindowBoundarySelector$WindowBoundaryMainSubscriber) {
            this.parent = flowableWindowBoundarySelector$WindowBoundaryMainSubscriber;
        }

        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            this.parent.openComplete();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            this.parent.openError(th);
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(B b) {
            this.parent.open(b);
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.setOnce(this, ktlVar)) {
                ktlVar.request(Long.MAX_VALUE);
            }
        }
    }

    public static final class a<T, V> extends f28<T> implements v28<V>, io.reactivex.rxjava3.disposables.a {
        public final FlowableWindowBoundarySelector$WindowBoundaryMainSubscriber<T, ?, V> j;
        public final UnicastProcessor<T> k;
        public final AtomicReference<ktl> l = new AtomicReference<>();
        public final AtomicBoolean m = new AtomicBoolean();

        public a(FlowableWindowBoundarySelector$WindowBoundaryMainSubscriber<T, ?, V> flowableWindowBoundarySelector$WindowBoundaryMainSubscriber, UnicastProcessor<T> unicastProcessor) {
            this.j = flowableWindowBoundarySelector$WindowBoundaryMainSubscriber;
            this.k = unicastProcessor;
        }

        public boolean B() {
            return !this.m.get() && this.m.compareAndSet(false, true);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            SubscriptionHelper.cancel(this.l);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.l.get() == SubscriptionHelper.CANCELLED;
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            this.j.close(this);
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            if (isDisposed()) {
                gfh.u(th);
            } else {
                this.j.closeError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(V v) {
            if (SubscriptionHelper.cancel(this.l)) {
                this.j.close(this);
            }
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.setOnce(this.l, ktlVar)) {
                ktlVar.request(Long.MAX_VALUE);
            }
        }

        @Override // com.oplus.aiunit.vision.f28
        public void x(itl<? super T> itlVar) {
            this.k.subscribe(itlVar);
            this.m.set(true);
        }
    }

    public static final class b<B> {
        public final B a;

        public b(B b) {
            this.a = b;
        }
    }

    public FlowableWindowBoundarySelector$WindowBoundaryMainSubscriber(itl<? super f28<T>> itlVar, j4f<B> j4fVar, g98<? super B, ? extends j4f<V>> g98Var, int i) {
        this.downstream = itlVar;
        this.open = j4fVar;
        this.closingIndicator = g98Var;
        this.bufferSize = i;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.downstreamCancelled.compareAndSet(false, true)) {
            if (this.windowCount.decrementAndGet() != 0) {
                this.startSubscriber.cancel();
                return;
            }
            this.upstream.cancel();
            this.startSubscriber.cancel();
            this.resources.dispose();
            this.error.tryTerminateAndReport();
            this.upstreamCanceled = true;
            drain();
        }
    }

    public void close(a<T, V> aVar) {
        this.queue.offer(aVar);
        drain();
    }

    public void closeError(Throwable th) {
        this.upstream.cancel();
        this.startSubscriber.cancel();
        this.resources.dispose();
        if (this.error.tryAddThrowableOrReport(th)) {
            this.upstreamDone = true;
            drain();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        itl<? super f28<T>> itlVar = this.downstream;
        pji<Object> pjiVar = this.queue;
        List<UnicastProcessor<T>> list = this.windows;
        int iAddAndGet = 1;
        while (true) {
            if (this.upstreamCanceled) {
                pjiVar.clear();
                list.clear();
            } else {
                boolean z = this.upstreamDone;
                Object objPoll = pjiVar.poll();
                boolean z2 = objPoll == null;
                if (z && (z2 || this.error.get() != null)) {
                    terminateDownstream(itlVar);
                    this.upstreamCanceled = true;
                } else if (z2) {
                    if (this.openDone && list.size() == 0) {
                        this.upstream.cancel();
                        this.startSubscriber.cancel();
                        this.resources.dispose();
                        terminateDownstream(itlVar);
                        this.upstreamCanceled = true;
                    }
                } else if (objPoll instanceof b) {
                    if (!this.downstreamCancelled.get()) {
                        long j = this.emitted;
                        if (this.requested.get() != j) {
                            this.emitted = j + 1;
                            try {
                                j4f<V> j4fVarApply = this.closingIndicator.apply(((b) objPoll).a);
                                Objects.requireNonNull(j4fVarApply, "The closingIndicator returned a null Publisher");
                                j4f<V> j4fVar = j4fVarApply;
                                this.windowCount.getAndIncrement();
                                UnicastProcessor<T> unicastProcessorE = UnicastProcessor.E(this.bufferSize, this);
                                a aVar = new a(this, unicastProcessorE);
                                itlVar.onNext(aVar);
                                if (aVar.B()) {
                                    unicastProcessorE.onComplete();
                                } else {
                                    list.add(unicastProcessorE);
                                    this.resources.a(aVar);
                                    j4fVar.subscribe(aVar);
                                }
                            } catch (Throwable th) {
                                u17.b(th);
                                this.upstream.cancel();
                                this.startSubscriber.cancel();
                                this.resources.dispose();
                                u17.b(th);
                                this.error.tryAddThrowableOrReport(th);
                                this.upstreamDone = true;
                            }
                        } else {
                            this.upstream.cancel();
                            this.startSubscriber.cancel();
                            this.resources.dispose();
                            this.error.tryAddThrowableOrReport(new MissingBackpressureException(FlowableWindowTimed.B(j)));
                            this.upstreamDone = true;
                        }
                    }
                } else if (objPoll instanceof a) {
                    UnicastProcessor<T> unicastProcessor = ((a) objPoll).k;
                    list.remove(unicastProcessor);
                    this.resources.b((io.reactivex.rxjava3.disposables.a) objPoll);
                    unicastProcessor.onComplete();
                } else {
                    Iterator<UnicastProcessor<T>> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onNext(objPoll);
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.startSubscriber.cancel();
        this.resources.dispose();
        this.upstreamDone = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.startSubscriber.cancel();
        this.resources.dispose();
        if (this.error.tryAddThrowableOrReport(th)) {
            this.upstreamDone = true;
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        this.queue.offer(t);
        drain();
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            this.downstream.onSubscribe(this);
            this.open.subscribe(this.startSubscriber);
            ktlVar.request(Long.MAX_VALUE);
        }
    }

    public void open(B b2) {
        this.queue.offer(new b(b2));
        drain();
    }

    public void openComplete() {
        this.openDone = true;
        drain();
    }

    public void openError(Throwable th) {
        this.upstream.cancel();
        this.resources.dispose();
        if (this.error.tryAddThrowableOrReport(th)) {
            this.upstreamDone = true;
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.a(this.requested, j);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.windowCount.decrementAndGet() == 0) {
            this.upstream.cancel();
            this.startSubscriber.cancel();
            this.resources.dispose();
            this.error.tryTerminateAndReport();
            this.upstreamCanceled = true;
            drain();
        }
    }

    public void terminateDownstream(itl<?> itlVar) {
        Throwable thTerminate = this.error.terminate();
        if (thTerminate == null) {
            Iterator<UnicastProcessor<T>> it = this.windows.iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            itlVar.onComplete();
            return;
        }
        if (thTerminate != ExceptionHelper.a) {
            Iterator<UnicastProcessor<T>> it2 = this.windows.iterator();
            while (it2.hasNext()) {
                it2.next().onError(thTerminate);
            }
            itlVar.onError(thTerminate);
        }
    }
}
