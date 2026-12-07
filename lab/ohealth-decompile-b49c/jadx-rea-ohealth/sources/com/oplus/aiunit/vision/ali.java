package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class ali<T> extends lki<T> {
    public final T i;

    public ali(T t) {
        this.i = t;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        eliVar.onSubscribe(io.reactivex.rxjava3.disposables.a.u());
        eliVar.onSuccess(this.i);
    }
}
