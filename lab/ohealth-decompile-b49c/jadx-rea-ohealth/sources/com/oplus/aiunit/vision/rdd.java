package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* loaded from: classes12.dex */
public final class rdd<T> extends yib<T> {
    public final udd<T> i;

    public static final class a<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
        public final ijb<? super T> i;
        public io.reactivex.rxjava3.disposables.a j;
        public T k;
        public boolean l;

        public a(ijb<? super T> ijbVar) {
            this.i = ijbVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.j.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.j.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            if (this.l) {
                return;
            }
            this.l = true;
            T t = this.k;
            this.k = null;
            if (t == null) {
                this.i.onComplete();
            } else {
                this.i.onSuccess(t);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            if (this.l) {
                gfh.u(th);
            } else {
                this.l = true;
                this.i.onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            if (this.l) {
                return;
            }
            if (this.k == null) {
                this.k = t;
                return;
            }
            this.l = true;
            this.j.dispose();
            this.i.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.j, aVar)) {
                this.j = aVar;
                this.i.onSubscribe(this);
            }
        }
    }

    public rdd(udd<T> uddVar) {
        this.i = uddVar;
    }

    @Override // com.oplus.aiunit.vision.yib
    public void m(ijb<? super T> ijbVar) {
        this.i.subscribe(new a(ijbVar));
    }
}
