package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;

/* loaded from: classes12.dex */
public final class mdd<T> extends k8<T, T> {
    public final g98<? super Throwable, ? extends udd<? extends T>> j;

    public static final class a<T> implements bed<T> {
        public final bed<? super T> i;
        public final g98<? super Throwable, ? extends udd<? extends T>> j;
        public final SequentialDisposable k = new SequentialDisposable();
        public boolean l;
        public boolean m;

        public a(bed<? super T> bedVar, g98<? super Throwable, ? extends udd<? extends T>> g98Var) {
            this.i = bedVar;
            this.j = g98Var;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.l = true;
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            if (this.l) {
                if (this.m) {
                    gfh.u(th);
                    return;
                } else {
                    this.i.onError(th);
                    return;
                }
            }
            this.l = true;
            try {
                udd<? extends T> uddVarApply = this.j.apply(th);
                if (uddVarApply != null) {
                    uddVarApply.subscribe(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th);
                this.i.onError(nullPointerException);
            } catch (Throwable th2) {
                u17.b(th2);
                this.i.onError(new CompositeException(th, th2));
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            this.i.onNext(t);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            this.k.replace(aVar);
        }
    }

    public mdd(udd<T> uddVar, g98<? super Throwable, ? extends udd<? extends T>> g98Var) {
        super(uddVar);
        this.j = g98Var;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        a aVar = new a(bedVar, this.j);
        bedVar.onSubscribe(aVar.k);
        this.i.subscribe(aVar);
    }
}
