package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableDelaySubscriptionOther$MainSubscriber<T> extends AtomicLong implements v28<T>, ktl {
    private static final long serialVersionUID = 2259811067697317255L;
    final itl<? super T> downstream;
    final j4f<? extends T> main;
    final FlowableDelaySubscriptionOther$MainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
    final AtomicReference<ktl> upstream = new AtomicReference<>();

    public final class OtherSubscriber extends AtomicReference<ktl> implements v28<Object> {
        private static final long serialVersionUID = -3892798459447644106L;

        public OtherSubscriber() {
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            if (get() != SubscriptionHelper.CANCELLED) {
                FlowableDelaySubscriptionOther$MainSubscriber.this.next();
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            if (get() != SubscriptionHelper.CANCELLED) {
                FlowableDelaySubscriptionOther$MainSubscriber.this.downstream.onError(th);
            } else {
                gfh.u(th);
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(Object obj) {
            ktl ktlVar = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (ktlVar != subscriptionHelper) {
                lazySet(subscriptionHelper);
                ktlVar.cancel();
                FlowableDelaySubscriptionOther$MainSubscriber.this.next();
            }
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.setOnce(this, ktlVar)) {
                ktlVar.request(Long.MAX_VALUE);
            }
        }
    }

    public FlowableDelaySubscriptionOther$MainSubscriber(itl<? super T> itlVar, j4f<? extends T> j4fVar) {
        this.downstream = itlVar;
        this.main = j4fVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        SubscriptionHelper.cancel(this.other);
        SubscriptionHelper.cancel(this.upstream);
    }

    public void next() {
        this.main.subscribe(this);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this, ktlVar);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            SubscriptionHelper.deferredRequest(this.upstream, this, j);
        }
    }
}
