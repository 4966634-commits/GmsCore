package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;

/* loaded from: classes12.dex */
public final class x28<T> implements v28<T> {
    public final itl<? super T> i;
    public final SubscriptionArbiter j;

    public x28(itl<? super T> itlVar, SubscriptionArbiter subscriptionArbiter) {
        this.i = itlVar;
        this.j = subscriptionArbiter;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.i.onComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.i.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        this.i.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        this.j.setSubscription(ktlVar);
    }
}
