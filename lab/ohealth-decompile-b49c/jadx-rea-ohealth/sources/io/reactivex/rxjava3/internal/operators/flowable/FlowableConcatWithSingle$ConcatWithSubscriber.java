package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.lli;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableConcatWithSingle$ConcatWithSubscriber<T> extends SinglePostCompleteSubscriber<T, T> implements eli<T> {
    private static final long serialVersionUID = -7346385463600070225L;
    lli<? extends T> other;
    final AtomicReference<io.reactivex.rxjava3.disposables.a> otherDisposable;

    public FlowableConcatWithSingle$ConcatWithSubscriber(itl<? super T> itlVar, lli<? extends T> lliVar) {
        super(itlVar);
        this.other = lliVar;
        this.otherDisposable = new AtomicReference<>();
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, com.oplus.aiunit.vision.ktl
    public void cancel() {
        super.cancel();
        DisposableHelper.dispose(this.otherDisposable);
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.upstream = SubscriptionHelper.CANCELLED;
        lli<? extends T> lliVar = this.other;
        this.other = null;
        lliVar.a(this);
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        DisposableHelper.setOnce(this.otherDisposable, aVar);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        complete(t);
    }
}
