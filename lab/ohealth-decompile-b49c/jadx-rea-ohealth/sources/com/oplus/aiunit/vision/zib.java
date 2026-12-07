package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class zib<T> implements ijb<T> {
    public final AtomicReference<io.reactivex.rxjava3.disposables.a> i;
    public final ijb<? super T> j;

    public zib(AtomicReference<io.reactivex.rxjava3.disposables.a> atomicReference, ijb<? super T> ijbVar) {
        this.i = atomicReference;
        this.j = ijbVar;
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onComplete() {
        this.j.onComplete();
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onError(Throwable th) {
        this.j.onError(th);
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        DisposableHelper.replace(this.i, aVar);
    }

    @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        this.j.onSuccess(t);
    }
}
