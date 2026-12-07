package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;

/* loaded from: classes12.dex */
public final class kjb<T> extends i8<T, T> {
    public final a04<? super io.reactivex.rxjava3.disposables.a> j;
    public final a04<? super T> k;
    public final a04<? super Throwable> l;
    public final qr m;
    public final qr n;
    public final qr o;

    public static final class a<T> implements ijb<T>, io.reactivex.rxjava3.disposables.a {
        public final ijb<? super T> i;
        public final kjb<T> j;
        public io.reactivex.rxjava3.disposables.a k;

        public a(ijb<? super T> ijbVar, kjb<T> kjbVar) {
            this.i = ijbVar;
            this.j = kjbVar;
        }

        public void a() {
            try {
                this.j.n.run();
            } catch (Throwable th) {
                u17.b(th);
                gfh.u(th);
            }
        }

        public void b(Throwable th) {
            try {
                this.j.l.accept(th);
            } catch (Throwable th2) {
                u17.b(th2);
                th = new CompositeException(th, th2);
            }
            this.k = DisposableHelper.DISPOSED;
            this.i.onError(th);
            a();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            try {
                this.j.o.run();
            } catch (Throwable th) {
                u17.b(th);
                gfh.u(th);
            }
            this.k.dispose();
            this.k = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onComplete() {
            io.reactivex.rxjava3.disposables.a aVar = this.k;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (aVar == disposableHelper) {
                return;
            }
            try {
                this.j.m.run();
                this.k = disposableHelper;
                this.i.onComplete();
                a();
            } catch (Throwable th) {
                u17.b(th);
                b(th);
            }
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onError(Throwable th) {
            if (this.k == DisposableHelper.DISPOSED) {
                gfh.u(th);
            } else {
                b(th);
            }
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.k, aVar)) {
                try {
                    this.j.j.accept(aVar);
                    this.k = aVar;
                    this.i.onSubscribe(this);
                } catch (Throwable th) {
                    u17.b(th);
                    aVar.dispose();
                    this.k = DisposableHelper.DISPOSED;
                    EmptyDisposable.error(th, this.i);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            io.reactivex.rxjava3.disposables.a aVar = this.k;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (aVar == disposableHelper) {
                return;
            }
            try {
                this.j.k.accept(t);
                this.k = disposableHelper;
                this.i.onSuccess(t);
                a();
            } catch (Throwable th) {
                u17.b(th);
                b(th);
            }
        }
    }

    public kjb(ljb<T> ljbVar, a04<? super io.reactivex.rxjava3.disposables.a> a04Var, a04<? super T> a04Var2, a04<? super Throwable> a04Var3, qr qrVar, qr qrVar2, qr qrVar3) {
        super(ljbVar);
        this.j = a04Var;
        this.k = a04Var2;
        this.l = a04Var3;
        this.m = qrVar;
        this.n = qrVar2;
        this.o = qrVar3;
    }

    @Override // com.oplus.aiunit.vision.yib
    public void m(ijb<? super T> ijbVar) {
        this.i.a(new a(ijbVar, this));
    }
}
