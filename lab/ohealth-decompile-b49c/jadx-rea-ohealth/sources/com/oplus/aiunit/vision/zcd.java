package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* loaded from: classes12.dex */
public final class zcd<T> extends lki<T> {
    public final udd<T> i;
    public final long j;
    public final T k;

    public static final class a<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
        public final eli<? super T> i;
        public final long j;
        public final T k;
        public io.reactivex.rxjava3.disposables.a l;
        public long m;
        public boolean n;

        public a(eli<? super T> eliVar, long j, T t) {
            this.i = eliVar;
            this.j = j;
            this.k = t;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.l.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.l.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            if (this.n) {
                return;
            }
            this.n = true;
            T t = this.k;
            if (t != null) {
                this.i.onSuccess(t);
            } else {
                this.i.onError(new NoSuchElementException());
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            if (this.n) {
                gfh.u(th);
            } else {
                this.n = true;
                this.i.onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            if (this.n) {
                return;
            }
            long j = this.m;
            if (j != this.j) {
                this.m = j + 1;
                return;
            }
            this.n = true;
            this.l.dispose();
            this.i.onSuccess(t);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.l, aVar)) {
                this.l = aVar;
                this.i.onSubscribe(this);
            }
        }
    }

    public zcd(udd<T> uddVar, long j, T t) {
        this.i = uddVar;
        this.j = j;
        this.k = t;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        this.i.subscribe(new a(eliVar, this.j, this.k));
    }
}
