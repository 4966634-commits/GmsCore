package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class pis implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.n i;
    public final /* synthetic */ Runnable j;

    public pis(whs whsVar, com.google.android.gms.measurement.internal.n nVar, Runnable runnable) {
        this.i = nVar;
        this.j = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.i.p0();
        this.i.v(this.j);
        this.i.u0();
    }
}
