package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class tk3 implements bl3 {
    public final AtomicReference<io.reactivex.rxjava3.disposables.a> i;
    public final bl3 j;

    public tk3(AtomicReference<io.reactivex.rxjava3.disposables.a> atomicReference, bl3 bl3Var) {
        this.i = atomicReference;
        this.j = bl3Var;
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onComplete() {
        this.j.onComplete();
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onError(Throwable th) {
        this.j.onError(th);
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        DisposableHelper.replace(this.i, aVar);
    }
}
