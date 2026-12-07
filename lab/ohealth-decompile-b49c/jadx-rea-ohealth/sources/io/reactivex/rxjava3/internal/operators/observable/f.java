package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;

/* loaded from: classes12.dex */
public final class f<T> implements bed<T> {
    public final ObservableSequenceEqualSingle$EqualCoordinator<T> i;
    public final c4l<T> j;
    public final int k;
    public volatile boolean l;
    public Throwable m;

    public f(ObservableSequenceEqualSingle$EqualCoordinator<T> observableSequenceEqualSingle$EqualCoordinator, int i, int i2) {
        this.i = observableSequenceEqualSingle$EqualCoordinator;
        this.k = i;
        this.j = new c4l<>(i2);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        this.l = true;
        this.i.drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        this.m = th;
        this.l = true;
        this.i.drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        this.j.offer(t);
        this.i.drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        this.i.setDisposable(aVar, this.k);
    }
}
