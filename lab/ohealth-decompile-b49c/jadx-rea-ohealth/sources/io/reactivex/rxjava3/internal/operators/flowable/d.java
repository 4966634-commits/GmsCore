package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;

/* loaded from: classes12.dex */
public final class d<T> implements v28<Object> {
    public final FlowableSamplePublisher$SamplePublisherSubscriber<T> i;

    public d(FlowableSamplePublisher$SamplePublisherSubscriber<T> flowableSamplePublisher$SamplePublisherSubscriber) {
        this.i = flowableSamplePublisher$SamplePublisherSubscriber;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.i.complete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.i.error(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(Object obj) {
        this.i.run();
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        this.i.setOther(ktlVar);
    }
}
