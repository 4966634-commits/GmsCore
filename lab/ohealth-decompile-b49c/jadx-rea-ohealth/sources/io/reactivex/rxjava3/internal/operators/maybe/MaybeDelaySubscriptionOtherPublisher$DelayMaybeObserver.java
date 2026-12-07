package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.ijb;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class MaybeDelaySubscriptionOtherPublisher$DelayMaybeObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements ijb<T> {
    private static final long serialVersionUID = 706635022205076709L;
    final ijb<? super T> downstream;

    public MaybeDelaySubscriptionOtherPublisher$DelayMaybeObserver(ijb<? super T> ijbVar) {
        this.downstream = ijbVar;
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        DisposableHelper.setOnce(this, aVar);
    }

    @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }
}
