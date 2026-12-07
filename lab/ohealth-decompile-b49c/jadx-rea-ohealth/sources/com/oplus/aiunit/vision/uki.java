package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class uki<T> extends lki<T> {
    public final lli<T> i;
    public final a04<? super T> j;

    public final class a implements eli<T> {
        public final eli<? super T> i;

        public a(eli<? super T> eliVar) {
            this.i = eliVar;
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
                uki.this.j.accept(t);
                this.i.onSuccess(t);
            } catch (Throwable th) {
                u17.b(th);
                this.i.onError(th);
            }
        }
    }

    public uki(lli<T> lliVar, a04<? super T> a04Var) {
        this.i = lliVar;
        this.j = a04Var;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        this.i.a(new a(eliVar));
    }
}
