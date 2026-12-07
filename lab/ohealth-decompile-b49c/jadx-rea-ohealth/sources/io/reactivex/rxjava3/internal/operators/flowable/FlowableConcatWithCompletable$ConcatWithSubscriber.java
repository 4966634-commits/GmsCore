package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.dl3;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableConcatWithCompletable$ConcatWithSubscriber<T> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements v28<T>, bl3, ktl {
    private static final long serialVersionUID = -7346385463600070225L;
    final itl<? super T> downstream;
    boolean inCompletable;
    dl3 other;
    ktl upstream;

    public FlowableConcatWithCompletable$ConcatWithSubscriber(itl<? super T> itlVar, dl3 dl3Var) {
        this.downstream = itlVar;
        this.other = dl3Var;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.upstream.cancel();
        DisposableHelper.dispose(this);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.inCompletable) {
            this.downstream.onComplete();
            return;
        }
        this.inCompletable = true;
        this.upstream = SubscriptionHelper.CANCELLED;
        dl3 dl3Var = this.other;
        this.other = null;
        dl3Var.a(this);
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
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        this.upstream.request(j);
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        DisposableHelper.setOnce(this, aVar);
    }
}
