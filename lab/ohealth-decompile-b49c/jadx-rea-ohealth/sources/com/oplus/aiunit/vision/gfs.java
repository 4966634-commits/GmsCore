package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzfp;

/* loaded from: classes3.dex */
public final class gfs implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ xcs j;

    public gfs(xcs xcsVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zznVar;
        this.j = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfp zzfpVar = this.j.d;
        if (zzfpVar == null) {
            this.j.zzj().B().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            ise.l(this.i);
            zzfpVar.zzg(this.i);
            this.j.g0();
        } catch (RemoteException e) {
            this.j.zzj().B().b("Failed to send measurementEnabled to the service", e);
        }
    }
}
