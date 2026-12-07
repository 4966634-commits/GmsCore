package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.on8;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableTakeUntil$TakeUntilMainSubscriber<T> extends AtomicInteger implements v28<T>, ktl {
    private static final long serialVersionUID = -4945480365982832967L;
    final itl<? super T> downstream;
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<ktl> upstream = new AtomicReference<>();
    final FlowableTakeUntil$TakeUntilMainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
    final AtomicThrowable error = new AtomicThrowable();

    public final class OtherSubscriber extends AtomicReference<ktl> implements v28<Object> {
        private static final long serialVersionUID = -3592821756711087922L;

        public OtherSubscriber() {
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            SubscriptionHelper.cancel(FlowableTakeUntil$TakeUntilMainSubscriber.this.upstream);
            FlowableTakeUntil$TakeUntilMainSubscriber flowableTakeUntil$TakeUntilMainSubscriber = FlowableTakeUntil$TakeUntilMainSubscriber.this;
            on8.b(flowableTakeUntil$TakeUntilMainSubscriber.downstream, flowableTakeUntil$TakeUntilMainSubscriber, flowableTakeUntil$TakeUntilMainSubscriber.error);
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            SubscriptionHelper.cancel(FlowableTakeUntil$TakeUntilMainSubscriber.this.upstream);
            FlowableTakeUntil$TakeUntilMainSubscriber flowableTakeUntil$TakeUntilMainSubscriber = FlowableTakeUntil$TakeUntilMainSubscriber.this;
            on8.d(flowableTakeUntil$TakeUntilMainSubscriber.downstream, th, flowableTakeUntil$TakeUntilMainSubscriber, flowableTakeUntil$TakeUntilMainSubscriber.error);
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(Object obj) {
            SubscriptionHelper.cancel(this);
            onComplete();
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            SubscriptionHelper.setOnce(this, ktlVar, Long.MAX_VALUE);
        }
    }

    public FlowableTakeUntil$TakeUntilMainSubscriber(itl<? super T> itlVar) {
        this.downstream = itlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        SubscriptionHelper.cancel(this.other);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        on8.b(this.downstream, this, this.error);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        SubscriptionHelper.cancel(this.other);
        on8.d(this.downstream, th, this, this.error);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        on8.f(this.downstream, t, this, this.error);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, ktlVar);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }
}
