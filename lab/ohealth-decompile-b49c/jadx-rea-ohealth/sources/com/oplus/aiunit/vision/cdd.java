package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;

/* loaded from: classes12.dex */
public final class cdd<T> extends ocd<T> {
    public final gxl<? extends Throwable> i;

    public cdd(gxl<? extends Throwable> gxlVar) {
        this.i = gxlVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        try {
            th = (Throwable) ExceptionHelper.c(this.i.get(), "Supplier returned a null Throwable.");
        } catch (Throwable th) {
            th = th;
            u17.b(th);
        }
        EmptyDisposable.error(th, bedVar);
    }
}
