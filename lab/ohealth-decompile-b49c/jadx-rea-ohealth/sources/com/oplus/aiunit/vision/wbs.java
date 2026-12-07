package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class wbs implements Runnable {
    public final /* synthetic */ was i;
    public final /* synthetic */ long j;
    public final /* synthetic */ ras k;

    public wbs(ras rasVar, was wasVar, long j) {
        this.i = wasVar;
        this.j = j;
        this.k = rasVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.k.J(this.i, false, this.j);
        ras rasVar = this.k;
        rasVar.e = null;
        rasVar.o().H(null);
    }
}
