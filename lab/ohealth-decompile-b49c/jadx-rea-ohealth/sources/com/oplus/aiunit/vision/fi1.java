package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* loaded from: classes12.dex */
public abstract class fi1<T, R> implements bed<T>, c6f<R> {
    public final bed<? super R> i;
    public io.reactivex.rxjava3.disposables.a j;
    public c6f<T> k;
    public boolean l;
    public int m;

    public fi1(bed<? super R> bedVar) {
        this.i = bedVar;
    }

    public void a() {
    }

    public boolean b() {
        return true;
    }

    public final void c(Throwable th) {
        u17.b(th);
        this.j.dispose();
        onError(th);
    }

    @Override // com.oplus.aiunit.vision.sji
    public void clear() {
        this.k.clear();
    }

    public final int d(int i) {
        c6f<T> c6fVar = this.k;
        if (c6fVar == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = c6fVar.requestFusion(i);
        if (iRequestFusion != 0) {
            this.m = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        this.j.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.j.isDisposed();
    }

    @Override // com.oplus.aiunit.vision.sji
    public boolean isEmpty() {
        return this.k.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.sji
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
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
    public final void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.j, aVar)) {
            this.j = aVar;
            if (aVar instanceof c6f) {
                this.k = (c6f) aVar;
            }
            if (b()) {
                this.i.onSubscribe(this);
                a();
            }
        }
    }
}
