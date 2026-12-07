package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class ycd<T> extends k8<T, T> {
    public final a04<? super io.reactivex.rxjava3.disposables.a> j;
    public final qr k;

    public ycd(ocd<T> ocdVar, a04<? super io.reactivex.rxjava3.disposables.a> a04Var, qr qrVar) {
        super(ocdVar);
        this.j = a04Var;
        this.k = qrVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(new gc6(bedVar, this.j, this.k));
    }
}
