package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzhn;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class jvr implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ zzhn j;

    public jvr(zzhn zzhnVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zznVar;
        this.j = zzhnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.j.zza.p0();
        com.google.android.gms.measurement.internal.n nVar = this.j.zza;
        com.google.android.gms.measurement.internal.zzn zznVar = this.i;
        nVar.zzl().i();
        nVar.q0();
        ise.f(zznVar.zza);
        nVar.f(zznVar);
    }
}
