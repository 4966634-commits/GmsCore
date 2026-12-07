package io.reactivex.rxjava3.internal.operators.mixed;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class MaybeFlatMapPublisher$FlatMapPublisherSubscriber<T, R> extends AtomicReference<ktl> implements v28<R>, ijb<T>, ktl {
    private static final long serialVersionUID = -8948264376121066672L;
    final itl<? super R> downstream;
    final g98<? super T, ? extends j4f<? extends R>> mapper;
    final AtomicLong requested = new AtomicLong();
    a upstream;

    public MaybeFlatMapPublisher$FlatMapPublisherSubscriber(itl<? super R> itlVar, g98<? super T, ? extends j4f<? extends R>> g98Var) {
        this.downstream = itlVar;
        this.mapper = g98Var;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.upstream.dispose();
        SubscriptionHelper.cancel(this);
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
    public void onNext(R r) {
        this.downstream.onNext(r);
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onSubscribe(a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        try {
            j4f<? extends R> j4fVarApply = this.mapper.apply(t);
            Objects.requireNonNull(j4fVarApply, "The mapper returned a null Publisher");
            j4f<? extends R> j4fVar = j4fVarApply;
            if (get() != SubscriptionHelper.CANCELLED) {
                j4fVar.subscribe(this);
            }
        } catch (Throwable th) {
            u17.b(th);
            this.downstream.onError(th);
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
