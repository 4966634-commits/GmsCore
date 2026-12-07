package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.r28;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;

/* loaded from: classes12.dex */
abstract class FlowableRepeatWhen$WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements v28<T> {
    private static final long serialVersionUID = -5604623027276966720L;
    protected final itl<? super T> downstream;
    protected final r28<U> processor;
    private long produced;
    protected final ktl receiver;

    public FlowableRepeatWhen$WhenSourceSubscriber(itl<? super T> itlVar, r28<U> r28Var, ktl ktlVar) {
        super(false);
        this.downstream = itlVar;
        this.processor = r28Var;
        this.receiver = ktlVar;
    }

    public final void again(U u) {
        setSubscription(EmptySubscription.INSTANCE);
        long j = this.produced;
        if (j != 0) {
            this.produced = 0L;
            produced(j);
        }
        this.receiver.request(1L);
        this.processor.onNext(u);
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter, com.oplus.aiunit.vision.ktl
    public final void cancel() {
        super.cancel();
        this.receiver.cancel();
    }

    public abstract /* synthetic */ void onComplete();

    public abstract /* synthetic */ void onError(Throwable th);

    @Override // com.oplus.aiunit.vision.itl
    public final void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public final void onSubscribe(ktl ktlVar) {
        setSubscription(ktlVar);
    }
}
