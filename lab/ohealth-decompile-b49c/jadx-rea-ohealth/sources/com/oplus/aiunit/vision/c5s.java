package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class c5s implements Runnable {
    public final /* synthetic */ long i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h j;

    public c5s(com.google.android.gms.measurement.internal.h hVar, long j) {
        this.i = j;
        this.j = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.e().m.b(this.i);
        this.j.zzj().A().b("Session timeout duration set", Long.valueOf(this.i));
    }
}
