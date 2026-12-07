package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;

/* loaded from: classes12.dex */
public final class gc6<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
    public final bed<? super T> i;
    public final a04<? super io.reactivex.rxjava3.disposables.a> j;
    public final qr k;
    public io.reactivex.rxjava3.disposables.a l;

    public gc6(bed<? super T> bedVar, a04<? super io.reactivex.rxjava3.disposables.a> a04Var, qr qrVar) {
        this.i = bedVar;
        this.j = a04Var;
        this.k = qrVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        io.reactivex.rxjava3.disposables.a aVar = this.l;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (aVar != disposableHelper) {
            this.l = disposableHelper;
            try {
                this.k.run();
            } catch (Throwable th) {
                u17.b(th);
                gfh.u(th);
            }
            aVar.dispose();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.l.isDisposed();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        io.reactivex.rxjava3.disposables.a aVar = this.l;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (aVar != disposableHelper) {
            this.l = disposableHelper;
            this.i.onComplete();
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        io.reactivex.rxjava3.disposables.a aVar = this.l;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (aVar == disposableHelper) {
            gfh.u(th);
        } else {
            this.l = disposableHelper;
            this.i.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        this.i.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        try {
            this.j.accept(aVar);
            if (DisposableHelper.validate(this.l, aVar)) {
                this.l = aVar;
                this.i.onSubscribe(this);
            }
        } catch (Throwable th) {
            u17.b(th);
            aVar.dispose();
            this.l = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th, this.i);
        }
    }
}
