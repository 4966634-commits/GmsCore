package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* loaded from: classes12.dex */
public final class tki<T> extends lki<T> {
    public final lli<T> i;
    public final a04<? super Throwable> j;

    public final class a implements eli<T> {
        public final eli<? super T> i;

        public a(eli<? super T> eliVar) {
            this.i = eliVar;
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            try {
                tki.this.j.accept(th);
            } catch (Throwable th2) {
                u17.b(th2);
                th = new CompositeException(th, th2);
            }
            this.i.onError(th);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            this.i.onSubscribe(aVar);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            this.i.onSuccess(t);
        }
    }

    public tki(lli<T> lliVar, a04<? super Throwable> a04Var) {
        this.i = lliVar;
        this.j = a04Var;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        this.i.a(new a(eliVar));
    }
}
