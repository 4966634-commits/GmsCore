package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.measurement.internal.zzfp;

/* loaded from: classes3.dex */
public final class lds implements Runnable {
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ zzdd m;
    public final /* synthetic */ xcs n;

    public lds(xcs xcsVar, String str, String str2, com.google.android.gms.measurement.internal.zzn zznVar, boolean z, zzdd zzddVar) {
        this.i = str;
        this.j = str2;
        this.k = zznVar;
        this.l = z;
        this.m = zzddVar;
        this.n = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = new Bundle();
        try {
            zzfp zzfpVar = this.n.d;
            if (zzfpVar == null) {
                this.n.zzj().B().c("Failed to get user properties; not connected to service", this.i, this.j);
                return;
            }
            ise.l(this.k);
            Bundle bundleB = lns.B(zzfpVar.zza(this.i, this.j, this.l, this.k));
            this.n.g0();
            this.n.f().M(this.m, bundleB);
        } catch (RemoteException e) {
            this.n.zzj().B().c("Failed to get user properties; remote exception", this.i, e);
        } finally {
            this.n.f().M(this.m, bundle);
        }
    }
}
