package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.measurement.internal.zzfp;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class sfs implements Runnable {
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn k;
    public final /* synthetic */ zzdd l;
    public final /* synthetic */ xcs m;

    public sfs(xcs xcsVar, String str, String str2, com.google.android.gms.measurement.internal.zzn zznVar, zzdd zzddVar) {
        this.i = str;
        this.j = str2;
        this.k = zznVar;
        this.l = zzddVar;
        this.m = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            zzfp zzfpVar = this.m.d;
            if (zzfpVar == null) {
                this.m.zzj().B().c("Failed to get conditional properties; not connected to service", this.i, this.j);
                return;
            }
            ise.l(this.k);
            ArrayList<Bundle> arrayListO0 = lns.o0(zzfpVar.zza(this.i, this.j, this.k));
            this.m.g0();
            this.m.f().O(this.l, arrayListO0);
        } catch (RemoteException e) {
            this.m.zzj().B().d("Failed to get conditional properties; remote exception", this.i, this.j, e);
        } finally {
            this.m.f().O(this.l, arrayList);
        }
    }
}
