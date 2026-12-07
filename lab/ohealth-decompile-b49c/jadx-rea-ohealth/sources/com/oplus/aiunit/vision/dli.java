package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes12.dex */
public final class dli<T, R> extends lki<R> {
    public final lli<? extends T> i;
    public final g98<? super T, ? extends R> j;

    public static final class a<T, R> implements eli<T> {
        public final eli<? super R> i;
        public final g98<? super T, ? extends R> j;

        public a(eli<? super R> eliVar, g98<? super T, ? extends R> g98Var) {
            this.i = eliVar;
            this.j = g98Var;
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            this.i.onError(th);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            this.i.onSubscribe(aVar);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            try {
                R rApply = this.j.apply(t);
                Objects.requireNonNull(rApply, "The mapper function returned a null value.");
                this.i.onSuccess(rApply);
            } catch (Throwable th) {
                u17.b(th);
                onError(th);
            }
        }
    }

    public dli(lli<? extends T> lliVar, g98<? super T, ? extends R> g98Var) {
        this.i = lliVar;
        this.j = g98Var;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super R> eliVar) {
        this.i.a(new a(eliVar, this.j));
    }
}
