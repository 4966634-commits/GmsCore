package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;

/* loaded from: classes12.dex */
public final class fdd<T> extends ocd<T> implements gxl<T> {
    public final Callable<? extends T> i;

    public fdd(Callable<? extends T> callable) {
        this.i = callable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(bedVar);
        bedVar.onSubscribe(deferredScalarDisposable);
        if (deferredScalarDisposable.isDisposed()) {
            return;
        }
        try {
            deferredScalarDisposable.complete(ExceptionHelper.c(this.i.call(), "Callable returned a null value."));
        } catch (Throwable th) {
            u17.b(th);
            if (deferredScalarDisposable.isDisposed()) {
                gfh.u(th);
            } else {
                bedVar.onError(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.gxl
    public T get() throws Throwable {
        return (T) ExceptionHelper.c(this.i.call(), "The Callable returned a null value.");
    }
}
