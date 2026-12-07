package com.oplus.aiunit.vision;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzfp;

/* loaded from: classes3.dex */
public final class kfs implements Runnable {
    public final /* synthetic */ boolean i = true;
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ zzac l;
    public final /* synthetic */ zzac m;
    public final /* synthetic */ xcs n;

    public kfs(xcs xcsVar, boolean z, com.google.android.gms.measurement.internal.zzn zznVar, boolean z2, zzac zzacVar, zzac zzacVar2) {
        this.j = zznVar;
        this.k = z2;
        this.l = zzacVar;
        this.m = zzacVar2;
        this.n = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzfp zzfpVar = this.n.d;
        if (zzfpVar == null) {
            this.n.zzj().B().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        if (this.i) {
            ise.l(this.j);
            this.n.F(zzfpVar, this.k ? null : this.l, this.j);
        } else {
            try {
                if (TextUtils.isEmpty(this.m.zza)) {
                    ise.l(this.j);
                    zzfpVar.zza(this.l, this.j);
                } else {
                    zzfpVar.zza(this.l);
                }
            } catch (RemoteException e) {
                this.n.zzj().B().b("Failed to send conditional user property to the service", e);
            }
        }
        this.n.g0();
    }
}
