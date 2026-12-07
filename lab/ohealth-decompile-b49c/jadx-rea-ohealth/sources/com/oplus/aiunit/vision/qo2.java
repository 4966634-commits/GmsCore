package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* loaded from: classes6.dex */
public final class qo2<T> extends ocd<f1h<T>> {
    public final bo2<T> i;

    public static final class a implements io.reactivex.rxjava3.disposables.a {
        public final bo2<?> i;
        public volatile boolean j;

        public a(bo2<?> bo2Var) {
            this.i = bo2Var;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.j = true;
            this.i.cancel();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.j;
        }
    }

    public qo2(bo2<T> bo2Var) {
        this.i = bo2Var;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super f1h<T>> bedVar) {
        bo2<T> bo2VarM4855clone = this.i.m4855clone();
        a aVar = new a(bo2VarM4855clone);
        bedVar.onSubscribe(aVar);
        if (aVar.isDisposed()) {
            return;
        }
        boolean z = false;
        try {
            f1h<T> f1hVarExecute = bo2VarM4855clone.execute();
            if (!aVar.isDisposed()) {
                bedVar.onNext(f1hVarExecute);
            }
            if (aVar.isDisposed()) {
                return;
            }
            try {
                bedVar.onComplete();
            } catch (Throwable th) {
                th = th;
                z = true;
                u17.b(th);
                if (z) {
                    gfh.u(th);
                    return;
                }
                if (aVar.isDisposed()) {
                    return;
                }
                try {
                    bedVar.onError(th);
                } catch (Throwable th2) {
                    u17.b(th2);
                    gfh.u(new CompositeException(th, th2));
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
