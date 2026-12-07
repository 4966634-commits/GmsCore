package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzhn;
import com.google.android.gms.measurement.internal.zzin;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class wxr implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ zzhn j;

    public wxr(zzhn zzhnVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zznVar;
        this.j = zzhnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException, NumberFormatException {
        this.j.zza.p0();
        com.google.android.gms.measurement.internal.n nVar = this.j.zza;
        com.google.android.gms.measurement.internal.zzn zznVar = this.i;
        nVar.zzl().i();
        nVar.q0();
        ise.f(zznVar.zza);
        if (nVar.a0().o(cuq.M0)) {
            nVar.d0(zznVar);
            nVar.b0(zznVar);
            return;
        }
        zzin zzinVarF = zzin.f(zznVar.zzt, zznVar.zzy);
        zzin zzinVarO = nVar.O(zznVar.zza);
        nVar.zzj().F().c("Setting storage consent, package, consent", zznVar.zza, zzinVarF);
        nVar.A(zznVar.zza, zzinVarF);
        if ((!ems.a() || !nVar.a0().o(cuq.d1)) && zzinVarF.u(zzinVarO)) {
            nVar.Z(zznVar);
        }
        com.google.android.gms.measurement.internal.b bVarD = com.google.android.gms.measurement.internal.b.d(zznVar.zzz);
        if (com.google.android.gms.measurement.internal.b.f.equals(bVarD)) {
            return;
        }
        nVar.zzj().F().c("Setting DMA consent. package, consent", zznVar.zza, bVarD);
        nVar.z(zznVar.zza, bVarD);
    }
}
