package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzfp;
import com.google.android.gms.measurement.internal.zzno;

/* loaded from: classes3.dex */
public final class pds implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ zzno k;
    public final /* synthetic */ xcs l;

    public pds(xcs xcsVar, com.google.android.gms.measurement.internal.zzn zznVar, boolean z, zzno zznoVar) {
        this.i = zznVar;
        this.j = z;
        this.k = zznoVar;
        this.l = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzfp zzfpVar = this.l.d;
        if (zzfpVar == null) {
            this.l.zzj().B().a("Discarding data. Failed to set user property");
            return;
        }
        ise.l(this.i);
        this.l.F(zzfpVar, this.j ? null : this.k, this.i);
        this.l.g0();
    }
}
