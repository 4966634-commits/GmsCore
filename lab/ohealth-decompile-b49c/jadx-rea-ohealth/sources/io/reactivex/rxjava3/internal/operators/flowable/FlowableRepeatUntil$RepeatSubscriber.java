package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.py1;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class FlowableRepeatUntil$RepeatSubscriber<T> extends AtomicInteger implements v28<T> {
    private static final long serialVersionUID = -7098360935104053232L;
    final itl<? super T> downstream;
    long produced;

    /* renamed from: sa, reason: collision with root package name */
    final SubscriptionArbiter f137sa;
    final j4f<? extends T> source;
    final py1 stop;

    public FlowableRepeatUntil$RepeatSubscriber(itl<? super T> itlVar, py1 py1Var, SubscriptionArbiter subscriptionArbiter, j4f<? extends T> j4fVar) {
        this.downstream = itlVar;
        this.f137sa = subscriptionArbiter;
        this.source = j4fVar;
        this.stop = py1Var;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        try {
            if (this.stop.getAsBoolean()) {
                this.downstream.onComplete();
            } else {
                subscribeNext();
            }
        } catch (Throwable th) {
            u17.b(th);
            this.downstream.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        this.f137sa.setSubscription(ktlVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.f137sa.isCancelled()) {
                long j = this.produced;
                if (j != 0) {
                    this.produced = 0L;
                    this.f137sa.produced(j);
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
