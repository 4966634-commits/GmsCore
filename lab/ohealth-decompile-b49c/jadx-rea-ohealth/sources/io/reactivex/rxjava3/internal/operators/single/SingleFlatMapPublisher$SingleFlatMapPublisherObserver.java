package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class SingleFlatMapPublisher$SingleFlatMapPublisherObserver<S, T> extends AtomicLong implements eli<S>, v28<T>, ktl {
    private static final long serialVersionUID = 7759721921468635667L;
    a disposable;
    final itl<? super T> downstream;
    final g98<? super S, ? extends j4f<? extends T>> mapper;
    final AtomicReference<ktl> parent = new AtomicReference<>();

    public SingleFlatMapPublisher$SingleFlatMapPublisherObserver(itl<? super T> itlVar, g98<? super S, ? extends j4f<? extends T>> g98Var) {
        this.downstream = itlVar;
        this.mapper = g98Var;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.disposable.dispose();
        SubscriptionHelper.cancel(this.parent);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(a aVar) {
        this.disposable = aVar;
        this.downstream.onSubscribe(this);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(S s) {
        try {
            j4f<? extends T> j4fVarApply = this.mapper.apply(s);
            Objects.requireNonNull(j4fVarApply, "the mapper returned a null Publisher");
            j4f<? extends T> j4fVar = j4fVarApply;
            if (this.parent.get() != SubscriptionHelper.CANCELLED) {
                j4fVar.subscribe(this);
            }
        } catch (Throwable th) {
            u17.b(th);
            this.downstream.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.parent, this, j);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        SubscriptionHelper.deferredSetOnce(this.parent, this, ktlVar);
    }
}
