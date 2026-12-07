package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public abstract class yv0<T> implements bed<T> {
    private static final String TAG = "AutoDisposeObserver";
    private io.reactivex.rxjava3.disposables.a d;

    private void dispose() {
        if (this.d.isDisposed()) {
            return;
        }
        this.d.dispose();
    }

    public abstract void next(T t);

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        f2b.c(TAG, " onComplete");
        dispose();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        f2b.c(TAG, " onError");
        dispose();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        next(t);
        dispose();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        this.d = aVar;
    }
}
