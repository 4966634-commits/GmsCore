package io.reactivex.rxjava3.internal.operators.mixed;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class CompletableAndThenPublisher$AndThenPublisherSubscriber<R> extends AtomicReference<ktl> implements v28<R>, bl3, ktl {
    private static final long serialVersionUID = -8948264376121066672L;
    final itl<? super R> downstream;
    j4f<? extends R> other;
    final AtomicLong requested = new AtomicLong();
    a upstream;

    public CompletableAndThenPublisher$AndThenPublisherSubscriber(itl<? super R> itlVar, j4f<? extends R> j4fVar) {
        this.downstream = itlVar;
        this.other = j4fVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.upstream.dispose();
        SubscriptionHelper.cancel(this);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        j4f<? extends R> j4fVar = this.other;
        if (j4fVar == null) {
            this.downstream.onComplete();
        } else {
            this.other = null;
            j4fVar.subscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(R r) {
        this.downstream.onNext(r);
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this, this.requested, j);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        SubscriptionHelper.deferredSetOnce(this, this.requested, ktlVar);
    }
}
