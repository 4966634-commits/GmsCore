package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzfp;

/* loaded from: classes3.dex */
public final class mes implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ Bundle j;
    public final /* synthetic */ xcs k;

    public mes(xcs xcsVar, com.google.android.gms.measurement.internal.zzn zznVar, Bundle bundle) {
        this.i = zznVar;
        this.j = bundle;
        this.k = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfp zzfpVar = this.k.d;
        if (zzfpVar == null) {
            this.k.zzj().B().a("Failed to send default event parameters to service");
            return;
        }
        try {
            ise.l(this.i);
            zzfpVar.zza(this.j, this.i);
        } catch (RemoteException e) {
            this.k.zzj().B().b("Failed to send default event parameters to service", e);
        }
    }
}
