package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public abstract class zb1<T> implements bed<T> {
    public abstract void a(Throwable th);

    public abstract void b(T t);

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        a(th);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        b(t);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
    }
}
