package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;

/* loaded from: classes12.dex */
public abstract class ei1<T, R> implements cr3<T>, h6f<R> {
    public final cr3<? super R> i;
    public ktl j;
    public h6f<T> k;
    public boolean l;
    public int m;

    public ei1(cr3<? super R> cr3Var) {
        this.i = cr3Var;
    }

    public void a() {
    }

    public boolean b() {
        return true;
    }

    public final void c(Throwable th) {
        u17.b(th);
        this.j.cancel();
        onError(th);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.j.cancel();
    }

    @Override // com.oplus.aiunit.vision.sji
    public void clear() {
        this.k.clear();
    }

    public final int d(int i) {
        h6f<T> h6fVar = this.k;
        if (h6fVar == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = h6fVar.requestFusion(i);
        if (iRequestFusion != 0) {
            this.m = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // com.oplus.aiunit.vision.sji
    public boolean isEmpty() {
        return this.k.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.sji
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.l) {
            return;
        }
        this.l = true;
        this.i.onComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.l) {
            gfh.u(th);
        } else {
            this.l = true;
            this.i.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public final void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.j, ktlVar)) {
            this.j = ktlVar;
            if (ktlVar instanceof h6f) {
                this.k = (h6f) ktlVar;
            }
            if (b()) {
                this.i.onSubscribe(this);
                a();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        this.j.request(j);
    }
}
