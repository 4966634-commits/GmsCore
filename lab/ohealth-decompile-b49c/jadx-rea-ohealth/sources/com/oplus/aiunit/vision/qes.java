package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzfp;

/* loaded from: classes3.dex */
public final class qes implements Runnable {
    public final /* synthetic */ was i;
    public final /* synthetic */ xcs j;

    public qes(xcs xcsVar, was wasVar) {
        this.i = wasVar;
        this.j = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfp zzfpVar = this.j.d;
        if (zzfpVar == null) {
            this.j.zzj().B().a("Failed to send current screen to service");
            return;
        }
        try {
            was wasVar = this.i;
            if (wasVar == null) {
                zzfpVar.zza(0L, (String) null, (String) null, this.j.zza().getPackageName());
            } else {
                zzfpVar.zza(wasVar.c, wasVar.a, wasVar.b, this.j.zza().getPackageName());
            }
            this.j.g0();
        } catch (RemoteException e) {
            this.j.zzj().B().b("Failed to send current screen to the service", e);
        }
    }
}
