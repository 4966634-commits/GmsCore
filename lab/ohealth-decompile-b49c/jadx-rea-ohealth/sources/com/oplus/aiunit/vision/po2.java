package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* loaded from: classes6.dex */
public final class po2<T> extends ocd<f1h<T>> {
    public final bo2<T> i;

    public static final class a<T> implements io.reactivex.rxjava3.disposables.a, yo2<T> {
        public final bo2<?> i;
        public final bed<? super f1h<T>> j;
        public volatile boolean k;
        public boolean l = false;

        public a(bo2<?> bo2Var, bed<? super f1h<T>> bedVar) {
            this.i = bo2Var;
            this.j = bedVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.k = true;
            this.i.cancel();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k;
        }

        @Override // com.oplus.aiunit.vision.yo2
        public void onFailure(bo2<T> bo2Var, Throwable th) {
            if (bo2Var.isCanceled()) {
                return;
            }
            try {
                this.j.onError(th);
            } catch (Throwable th2) {
                u17.b(th2);
                gfh.u(new CompositeException(th, th2));
            }
        }

        @Override // com.oplus.aiunit.vision.yo2
        public void onResponse(bo2<T> bo2Var, f1h<T> f1hVar) {
            if (this.k) {
                return;
            }
            try {
                this.j.onNext(f1hVar);
                if (this.k) {
                    return;
                }
                this.l = true;
                this.j.onComplete();
            } catch (Throwable th) {
                u17.b(th);
                if (this.l) {
                    gfh.u(th);
                    return;
                }
                if (this.k) {
                    return;
                }
                try {
                    this.j.onError(th);
                } catch (Throwable th2) {
                    u17.b(th2);
                    gfh.u(new CompositeException(th, th2));
                }
            }
        }
    }

    public po2(bo2<T> bo2Var) {
        this.i = bo2Var;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super f1h<T>> bedVar) {
        bo2<T> bo2VarM4855clone = this.i.m4855clone();
        a aVar = new a(bo2VarM4855clone, bedVar);
        bedVar.onSubscribe(aVar);
        if (aVar.isDisposed()) {
            return;
        }
        bo2VarM4855clone.h(aVar);
    }
}
