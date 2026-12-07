package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.measurement.internal.zzfp;

/* loaded from: classes3.dex */
public final class ies implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ zzdd j;
    public final /* synthetic */ xcs k;

    public ies(xcs xcsVar, com.google.android.gms.measurement.internal.zzn zznVar, zzdd zzddVar) {
        this.i = zznVar;
        this.j = zzddVar;
        this.k = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!this.k.e().H().B()) {
                this.k.zzj().H().a("Analytics storage consent denied; will not get app instance id");
                this.k.m().S0(null);
                this.k.e().i.b(null);
                return;
            }
            zzfp zzfpVar = this.k.d;
            if (zzfpVar == null) {
                this.k.zzj().B().a("Failed to get app instance id");
                return;
            }
            ise.l(this.i);
            String strZzb = zzfpVar.zzb(this.i);
            if (strZzb != null) {
                this.k.m().S0(strZzb);
                this.k.e().i.b(strZzb);
            }
            this.k.g0();
            this.k.f().N(this.j, strZzb);
        } catch (RemoteException e) {
            this.k.zzj().B().b("Failed to get app instance id", e);
        } finally {
            this.k.f().N(this.j, null);
        }
    }
}
