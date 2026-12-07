package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* loaded from: classes12.dex */
public final class fli<T> extends lki<T> {
    public final lli<? extends T> i;
    public final g98<? super Throwable, ? extends T> j;
    public final T k;

    public final class a implements eli<T> {
        public final eli<? super T> i;

        public a(eli<? super T> eliVar) {
            this.i = eliVar;
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            T tApply;
            fli fliVar = fli.this;
            g98<? super Throwable, ? extends T> g98Var = fliVar.j;
            if (g98Var != null) {
                try {
                    tApply = g98Var.apply(th);
                } catch (Throwable th2) {
                    u17.b(th2);
                    this.i.onError(new CompositeException(th, th2));
                    return;
                }
            } else {
                tApply = fliVar.k;
            }
            if (tApply != null) {
                this.i.onSuccess(tApply);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
            nullPointerException.initCause(th);
            this.i.onError(nullPointerException);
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

    public fli(lli<? extends T> lliVar, g98<? super Throwable, ? extends T> g98Var, T t) {
        this.i = lliVar;
        this.j = g98Var;
        this.k = t;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        this.i.a(new a(eliVar));
    }
}
