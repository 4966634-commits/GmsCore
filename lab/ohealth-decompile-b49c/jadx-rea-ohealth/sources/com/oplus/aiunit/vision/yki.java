package com.oplus.aiunit.vision;

import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes12.dex */
public final class yki<T> extends lki<T> {
    public final Callable<? extends T> i;

    public yki(Callable<? extends T> callable) {
        this.i = callable;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        io.reactivex.rxjava3.disposables.a aVarEmpty = io.reactivex.rxjava3.disposables.a.empty();
        eliVar.onSubscribe(aVarEmpty);
        if (aVarEmpty.isDisposed()) {
            return;
        }
        try {
            T tCall = this.i.call();
            Objects.requireNonNull(tCall, "The callable returned a null value");
            if (aVarEmpty.isDisposed()) {
                return;
            }
            eliVar.onSuccess(tCall);
        } catch (Throwable th) {
            u17.b(th);
            if (aVarEmpty.isDisposed()) {
                gfh.u(th);
            } else {
                eliVar.onError(th);
            }
        }
    }
}
