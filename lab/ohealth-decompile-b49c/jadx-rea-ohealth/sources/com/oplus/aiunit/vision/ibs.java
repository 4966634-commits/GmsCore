package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class ibs implements Runnable {
    public final /* synthetic */ long i;
    public final /* synthetic */ ras j;

    public ibs(ras rasVar, long j) {
        this.i = j;
        this.j = rasVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.j().q(this.i);
        this.j.e = null;
    }
}
