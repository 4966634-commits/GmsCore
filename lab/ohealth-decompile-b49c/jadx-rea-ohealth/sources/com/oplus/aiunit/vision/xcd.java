package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* loaded from: classes12.dex */
public final class xcd<T> extends k8<T, T> {
    public final a04<? super T> j;
    public final a04<? super Throwable> k;
    public final qr l;
    public final qr m;

    public static final class a<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
        public final bed<? super T> i;
        public final a04<? super T> j;
        public final a04<? super Throwable> k;
        public final qr l;
        public final qr m;
        public io.reactivex.rxjava3.disposables.a n;
        public boolean o;

        public a(bed<? super T> bedVar, a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar, qr qrVar2) {
            this.i = bedVar;
            this.j = a04Var;
            this.k = a04Var2;
            this.l = qrVar;
            this.m = qrVar2;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.n.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.n.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            if (this.o) {
                return;
            }
            try {
                this.l.run();
                this.o = true;
                this.i.onComplete();
                try {
                    this.m.run();
                } catch (Throwable th) {
                    u17.b(th);
                    gfh.u(th);
                }
            } catch (Throwable th2) {
                u17.b(th2);
                onError(th2);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            if (this.o) {
                gfh.u(th);
                return;
            }
            this.o = true;
            try {
                this.k.accept(th);
            } catch (Throwable th2) {
                u17.b(th2);
                th = new CompositeException(th, th2);
            }
            this.i.onError(th);
            try {
                this.m.run();
            } catch (Throwable th3) {
                u17.b(th3);
                gfh.u(th3);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            if (this.o) {
                return;
            }
            try {
                this.j.accept(t);
                this.i.onNext(t);
            } catch (Throwable th) {
                u17.b(th);
                this.n.dispose();
                onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.n, aVar)) {
                this.n = aVar;
                this.i.onSubscribe(this);
            }
        }
    }

    public xcd(udd<T> uddVar, a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar, qr qrVar2) {
        super(uddVar);
        this.j = a04Var;
        this.k = a04Var2;
        this.l = qrVar;
        this.m = qrVar2;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(new a(bedVar, this.j, this.k, this.l, this.m));
    }
}
