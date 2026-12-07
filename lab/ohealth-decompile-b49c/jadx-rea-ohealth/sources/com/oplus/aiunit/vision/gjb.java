package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class gjb<T> extends yib<T> implements lph<T> {
    public final T i;

    public gjb(T t) {
        this.i = t;
    }

    @Override // com.oplus.aiunit.vision.lph, com.oplus.aiunit.vision.gxl
    public T get() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.yib
    public void m(ijb<? super T> ijbVar) {
        ijbVar.onSubscribe(io.reactivex.rxjava3.disposables.a.u());
        ijbVar.onSuccess(this.i);
    }
}
