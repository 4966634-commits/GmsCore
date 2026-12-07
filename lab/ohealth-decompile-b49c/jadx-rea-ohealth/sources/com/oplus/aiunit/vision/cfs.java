package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzfp;

/* loaded from: classes3.dex */
public final class cfs implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ xcs j;

    public cfs(xcs xcsVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zznVar;
        this.j = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfp zzfpVar = this.j.d;
        if (zzfpVar == null) {
            this.j.zzj().B().a("Failed to send consent settings to service");
            return;
        }
        try {
            ise.l(this.i);
            zzfpVar.zze(this.i);
            this.j.g0();
        } catch (RemoteException e) {
            this.j.zzj().B().b("Failed to send consent settings to the service", e);
        }
    }
}
