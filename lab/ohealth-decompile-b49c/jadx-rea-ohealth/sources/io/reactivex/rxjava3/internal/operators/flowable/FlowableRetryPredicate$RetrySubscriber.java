package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.vse;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class FlowableRetryPredicate$RetrySubscriber<T> extends AtomicInteger implements v28<T> {
    private static final long serialVersionUID = -7098360935104053232L;
    final itl<? super T> downstream;
    final vse<? super Throwable> predicate;
    long produced;
    long remaining;

    /* renamed from: sa, reason: collision with root package name */
    final SubscriptionArbiter f139sa;
    final j4f<? extends T> source;

    public FlowableRetryPredicate$RetrySubscriber(itl<? super T> itlVar, long j, vse<? super Throwable> vseVar, SubscriptionArbiter subscriptionArbiter, j4f<? extends T> j4fVar) {
        this.downstream = itlVar;
        this.f139sa = subscriptionArbiter;
        this.source = j4fVar;
        this.predicate = vseVar;
        this.remaining = j;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        long j = this.remaining;
        if (j != Long.MAX_VALUE) {
            this.remaining = j - 1;
        }
        if (j == 0) {
            this.downstream.onError(th);
            return;
        }
        try {
            if (this.predicate.test(th)) {
                subscribeNext();
            } else {
                this.downstream.onError(th);
            }
        } catch (Throwable th2) {
            u17.b(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        this.f139sa.setSubscription(ktlVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.f139sa.isCancelled()) {
                long j = this.produced;
                if (j != 0) {
                    this.produced = 0L;
                    this.f139sa.produced(j);
                }
                this.source.subscribe(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }
}
