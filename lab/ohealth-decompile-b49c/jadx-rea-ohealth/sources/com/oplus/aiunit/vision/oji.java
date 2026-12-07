package com.oplus.aiunit.vision;

/* loaded from: classes8.dex */
public class oji<O> implements bed<O> {
    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        f2b.u("SimpleObserver", " --> Observer onComplete ");
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        f2b.h("SimpleObserver", " --> Observer onError ", th);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(O o) {
        f2b.u("SimpleObserver", " --> Observer onNext " + o);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        f2b.u("SimpleObserver", " --> Observer onSubscribe " + aVar);
    }
}
