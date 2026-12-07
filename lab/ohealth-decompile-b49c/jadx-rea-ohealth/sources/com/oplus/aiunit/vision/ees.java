package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzfp;

/* loaded from: classes3.dex */
public final class ees implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ xcs j;

    public ees(xcs xcsVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zznVar;
        this.j = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzfp zzfpVar = this.j.d;
        if (zzfpVar == null) {
            this.j.zzj().B().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            ise.l(this.i);
            zzfpVar.zzc(this.i);
            this.j.l().E();
            this.j.F(zzfpVar, null, this.i);
            this.j.g0();
        } catch (RemoteException e) {
            this.j.zzj().B().b("Failed to send app launch to the service", e);
        }
    }
}
