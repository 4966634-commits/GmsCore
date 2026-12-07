package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.h28;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;

/* loaded from: classes12.dex */
final class FlowableConcatMap$ConcatMapInner<R> extends SubscriptionArbiter implements v28<R> {
    private static final long serialVersionUID = 897683679971470653L;
    final h28<R> parent;
    long produced;

    public FlowableConcatMap$ConcatMapInner(h28<R> h28Var) {
        super(false);
        this.parent = h28Var;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        long j = this.produced;
        if (j != 0) {
            this.produced = 0L;
            produced(j);
        }
        this.parent.innerComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        long j = this.produced;
        if (j != 0) {
            this.produced = 0L;
            produced(j);
        }
        this.parent.innerError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(R r) {
        this.produced++;
        this.parent.innerNext(r);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        setSubscription(ktlVar);
    }
}
