package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
abstract class FlowableSamplePublisher$SamplePublisherSubscriber<T> extends AtomicReference<T> implements v28<T>, ktl {
    private static final long serialVersionUID = -3517602651313910099L;
    final itl<? super T> downstream;
    final j4f<?> sampler;
    ktl upstream;
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<ktl> other = new AtomicReference<>();

    public FlowableSamplePublisher$SamplePublisherSubscriber(itl<? super T> itlVar, j4f<?> j4fVar) {
        this.downstream = itlVar;
        this.sampler = j4fVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        SubscriptionHelper.cancel(this.other);
        this.upstream.cancel();
    }

    public void complete() {
        this.upstream.cancel();
        completion();
    }

    public abstract void completion();

    public void emit() {
        T andSet = getAndSet(null);
        if (andSet != null) {
            if (this.requested.get() != 0) {
                this.downstream.onNext(andSet);
                b01.e(this.requested, 1L);
            } else {
                cancel();
                this.downstream.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
            }
        }
    }

    public void error(Throwable th) {
        this.upstream.cancel();
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        completion();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        lazySet(t);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            this.downstream.onSubscribe(this);
            if (this.other.get() == null) {
                this.sampler.subscribe(new d(this));
                ktlVar.request(Long.MAX_VALUE);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.a(this.requested, j);
        }
    }

    public abstract void run();

    public void setOther(ktl ktlVar) {
        SubscriptionHelper.setOnce(this.other, ktlVar, Long.MAX_VALUE);
    }
}
