package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* loaded from: classes12.dex */
public final class cjb<T> extends i8<T, T> {
    public final vse<? super T> j;

    public static final class a<T> implements ijb<T>, io.reactivex.rxjava3.disposables.a {
        public final ijb<? super T> i;
        public final vse<? super T> j;
        public io.reactivex.rxjava3.disposables.a k;

        public a(ijb<? super T> ijbVar, vse<? super T> vseVar) {
            this.i = ijbVar;
            this.j = vseVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            io.reactivex.rxjava3.disposables.a aVar = this.k;
            this.k = DisposableHelper.DISPOSED;
            aVar.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onComplete() {
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onError(Throwable th) {
            this.i.onError(th);
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.k, aVar)) {
                this.k = aVar;
                this.i.onSubscribe(this);
            }
        }

        @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            try {
                if (this.j.test(t)) {
                    this.i.onSuccess(t);
                } else {
                    this.i.onComplete();
                }
            } catch (Throwable th) {
                u17.b(th);
                this.i.onError(th);
            }
        }
    }

    public cjb(ljb<T> ljbVar, vse<? super T> vseVar) {
        super(ljbVar);
        this.j = vseVar;
    }

    @Override // com.oplus.aiunit.vision.yib
    public void m(ijb<? super T> ijbVar) {
        this.i.a(new a(ijbVar, this.j));
    }
}
