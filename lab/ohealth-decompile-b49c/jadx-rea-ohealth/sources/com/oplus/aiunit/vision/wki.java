package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;

/* loaded from: classes12.dex */
public final class wki<T> extends lki<T> {
    public final gxl<? extends Throwable> i;

    public wki(gxl<? extends Throwable> gxlVar) {
        this.i = gxlVar;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        try {
            th = (Throwable) ExceptionHelper.c(this.i.get(), "Supplier returned a null Throwable.");
        } catch (Throwable th) {
            th = th;
            u17.b(th);
        }
        EmptyDisposable.error(th, eliVar);
    }
}
