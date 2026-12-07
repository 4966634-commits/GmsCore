package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.eli;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;

/* loaded from: classes12.dex */
final class SingleToObservable$SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements eli<T> {
    private static final long serialVersionUID = 3786543492451018833L;
    a upstream;

    public SingleToObservable$SingleToObservableObserver(bed<? super T> bedVar) {
        super(bedVar);
    }

    @Override // io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable, io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.a
    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        error(th);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        complete(t);
    }
}
