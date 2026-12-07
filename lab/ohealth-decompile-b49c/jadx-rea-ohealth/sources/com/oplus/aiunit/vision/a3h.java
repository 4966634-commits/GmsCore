package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class a3h<T> implements eli<T> {
    public final AtomicReference<io.reactivex.rxjava3.disposables.a> i;
    public final eli<? super T> j;

    public a3h(AtomicReference<io.reactivex.rxjava3.disposables.a> atomicReference, eli<? super T> eliVar) {
        this.i = atomicReference;
        this.j = eliVar;
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        this.j.onError(th);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        DisposableHelper.replace(this.i, aVar);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        this.j.onSuccess(t);
    }
}
