package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzin;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class ams implements Callable<String> {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.n j;

    public ams(com.google.android.gms.measurement.internal.n nVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zznVar;
        this.j = nVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        if (!this.j.O((String) ise.l(this.i.zza)).B() || !zzin.q(this.i.zzt).B()) {
            this.j.zzj().F().a("Analytics storage consent denied. Returning null app instance id");
            return null;
        }
        bgr bgrVarF = this.j.f(this.i);
        if (bgrVarF != null) {
            return bgrVarF.l();
        }
        this.j.zzj().G().a("App info was null when attempting to get app instance id");
        return null;
    }
}
