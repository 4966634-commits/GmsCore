package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* loaded from: classes12.dex */
public final class xdd<T> extends k8<T, T> {
    public final vse<? super T> j;

    public static final class a<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
        public final bed<? super T> i;
        public final vse<? super T> j;
        public io.reactivex.rxjava3.disposables.a k;
        public boolean l;

        public a(bed<? super T> bedVar, vse<? super T> vseVar) {
            this.i = bedVar;
            this.j = vseVar;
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
            if (this.l) {
                return;
            }
            this.l = true;
            this.i.onComplete();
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
            this.i.onNext(t);
            try {
                if (this.j.test(t)) {
                    this.l = true;
                    this.k.dispose();
                    this.i.onComplete();
                }
            } catch (Throwable th) {
                u17.b(th);
                this.k.dispose();
                onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.k, aVar)) {
                this.k = aVar;
                this.i.onSubscribe(this);
            }
        }
    }

    public xdd(udd<T> uddVar, vse<? super T> vseVar) {
        super(uddVar);
        this.j = vseVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(new a(bedVar, this.j));
    }
}
