package com.oplus.aiunit.vision;

import java.util.concurrent.Callable;

/* loaded from: classes12.dex */
public final class fjb<T> extends yib<T> implements gxl<T> {
    public final Callable<? extends T> i;

    public fjb(Callable<? extends T> callable) {
        this.i = callable;
    }

    @Override // com.oplus.aiunit.vision.gxl
    public T get() throws Exception {
        return this.i.call();
    }

    @Override // com.oplus.aiunit.vision.yib
    public void m(ijb<? super T> ijbVar) {
        io.reactivex.rxjava3.disposables.a aVarEmpty = io.reactivex.rxjava3.disposables.a.empty();
        ijbVar.onSubscribe(aVarEmpty);
        if (aVarEmpty.isDisposed()) {
            return;
        }
        try {
            T tCall = this.i.call();
            if (aVarEmpty.isDisposed()) {
                return;
            }
            if (tCall == null) {
                ijbVar.onComplete();
            } else {
                ijbVar.onSuccess(tCall);
            }
        } catch (Throwable th) {
            u17.b(th);
            if (aVarEmpty.isDisposed()) {
                gfh.u(th);
            } else {
                ijbVar.onError(th);
            }
        }
    }
}
