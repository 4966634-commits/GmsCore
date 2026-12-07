package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.a38;
import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.processors.UnicastProcessor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class FlowableWindow$WindowSkipSubscriber<T> extends AtomicInteger implements v28<T>, ktl, Runnable {
    private static final long serialVersionUID = -8792836352386833856L;
    final int bufferSize;
    final itl<? super f28<T>> downstream;
    final AtomicBoolean firstRequest;
    long index;
    final AtomicBoolean once;
    final long size;
    final long skip;
    ktl upstream;
    UnicastProcessor<T> window;

    public FlowableWindow$WindowSkipSubscriber(itl<? super f28<T>> itlVar, long j, long j2, int i) {
        super(1);
        this.downstream = itlVar;
        this.size = j;
        this.skip = j2;
        this.once = new AtomicBoolean();
        this.firstRequest = new AtomicBoolean();
        this.bufferSize = i;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.once.compareAndSet(false, true)) {
            run();
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        UnicastProcessor<T> unicastProcessor = this.window;
        if (unicastProcessor != null) {
            this.window = null;
            unicastProcessor.onComplete();
        }
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        UnicastProcessor<T> unicastProcessor = this.window;
        if (unicastProcessor != null) {
            this.window = null;
            unicastProcessor.onError(th);
        }
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        a38 a38Var;
        long j = this.index;
        UnicastProcessor<T> unicastProcessorE = this.window;
        if (j == 0) {
            getAndIncrement();
            unicastProcessorE = UnicastProcessor.E(this.bufferSize, this);
            this.window = unicastProcessorE;
            a38Var = new a38(unicastProcessorE);
            this.downstream.onNext(a38Var);
        } else {
            a38Var = null;
        }
        long j2 = j + 1;
        if (unicastProcessorE != null) {
            unicastProcessorE.onNext(t);
        }
        if (j2 == this.size) {
            this.window = null;
            unicastProcessorE.onComplete();
        }
        if (j2 == this.skip) {
            this.index = 0L;
        } else {
            this.index = j2;
        }
        if (a38Var == null || !a38Var.B()) {
            return;
        }
        a38Var.j.onComplete();
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            if (this.firstRequest.get() || !this.firstRequest.compareAndSet(false, true)) {
                this.upstream.request(b01.d(this.skip, j));
            } else {
                this.upstream.request(b01.c(b01.d(this.size, j), b01.d(this.skip - this.size, j - 1)));
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}
