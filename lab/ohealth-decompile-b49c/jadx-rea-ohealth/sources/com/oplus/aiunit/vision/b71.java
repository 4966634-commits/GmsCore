package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public abstract class b71<T> extends hc6<T> {
    public abstract void b(T t);

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        hnp.g("BaseDisposableObserver", th.getMessage());
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        b(t);
    }
}
