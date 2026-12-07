package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class tcd<T> extends ocd<T> {
    public final gxl<? extends udd<? extends T>> i;

    public tcd(gxl<? extends udd<? extends T>> gxlVar) {
        this.i = gxlVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        try {
            udd<? extends T> uddVar = this.i.get();
            Objects.requireNonNull(uddVar, "The supplier returned a null ObservableSource");
            uddVar.subscribe(bedVar);
        } catch (Throwable th) {
            u17.b(th);
            EmptyDisposable.error(th, bedVar);
        }
    }
}
