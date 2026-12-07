package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class xls implements Runnable {
    public final /* synthetic */ sms i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.n j;

    public xls(com.google.android.gms.measurement.internal.n nVar, sms smsVar) {
        this.i = smsVar;
        this.j = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.measurement.internal.n.s(this.j, this.i);
        this.j.t0();
    }
}
