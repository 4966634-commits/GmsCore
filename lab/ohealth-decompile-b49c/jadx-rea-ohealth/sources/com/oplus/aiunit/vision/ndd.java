package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* loaded from: classes12.dex */
public final class ndd<T> extends k8<T, T> {
    public final g98<? super Throwable, ? extends T> j;

    public static final class a<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
        public final bed<? super T> i;
        public final g98<? super Throwable, ? extends T> j;
        public io.reactivex.rxjava3.disposables.a k;

        public a(bed<? super T> bedVar, g98<? super Throwable, ? extends T> g98Var) {
            this.i = bedVar;
            this.j = g98Var;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.k.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            try {
                T tApply = this.j.apply(th);
                if (tApply != null) {
                    this.i.onNext(tApply);
                    this.i.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    this.i.onError(nullPointerException);
                }
            } catch (Throwable th2) {
                u17.b(th2);
                this.i.onError(new CompositeException(th, th2));
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            this.i.onNext(t);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.k, aVar)) {
                this.k = aVar;
                this.i.onSubscribe(this);
            }
        }
    }

    public ndd(udd<T> uddVar, g98<? super Throwable, ? extends T> g98Var) {
        super(uddVar);
        this.j = g98Var;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(new a(bedVar, this.j));
    }
}
