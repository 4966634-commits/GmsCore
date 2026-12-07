package com.oplus.aiunit.vision;

import androidx.annotation.CallSuper;

@Deprecated
/* loaded from: classes8.dex */
public abstract class neh<T> extends nfh<T> {
    public String k;

    @Override // com.oplus.aiunit.vision.nfh, io.reactivex.rxjava3.disposables.a
    public void dispose() {
        super.dispose();
        r0();
    }

    @Override // com.oplus.aiunit.vision.bed
    @CallSuper
    public void onComplete() {
        r0();
    }

    @Override // com.oplus.aiunit.vision.bed
    @CallSuper
    public void onError(Throwable th) {
        r0();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        try {
            s0(t);
        } catch (Exception e) {
            f2b.g("RxBusReceiver", e.getMessage() + "");
        }
    }

    public final void r0() {
        if (this.k != null) {
            heh.b().a(this.k);
        }
    }

    public abstract void s0(T t);

    public void t0(String str) {
        this.k = str;
    }
}
