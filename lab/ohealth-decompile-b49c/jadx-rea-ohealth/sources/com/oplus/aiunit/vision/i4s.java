package com.oplus.aiunit.vision;

import android.util.SparseArray;
import com.google.android.gms.measurement.internal.zzmu;

/* loaded from: classes3.dex */
public final class i4s implements ba8<Object> {
    public final /* synthetic */ zzmu a;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h b;

    public i4s(com.google.android.gms.measurement.internal.h hVar, zzmu zzmuVar) {
        this.a = zzmuVar;
        this.b = hVar;
    }

    @Override // com.oplus.aiunit.vision.ba8
    public final void onFailure(Throwable th) {
        this.b.i();
        this.b.i = false;
        if (!this.b.b().o(cuq.H0)) {
            this.b.A0();
            this.b.zzj().B().b("registerTriggerAsync failed with throwable", th);
            return;
        }
        this.b.u0().add(this.a);
        if (this.b.j > 64) {
            this.b.j = 1;
            this.b.zzj().G().c("registerTriggerAsync failed. May try later. App ID, throwable", nkr.q(this.b.k().A()), nkr.q(th.toString()));
            return;
        }
        this.b.zzj().G().d("registerTriggerAsync failed. App ID, delay in seconds, throwable", nkr.q(this.b.k().A()), nkr.q(String.valueOf(this.b.j)), nkr.q(th.toString()));
        com.google.android.gms.measurement.internal.h hVar = this.b;
        com.google.android.gms.measurement.internal.h.H0(hVar, hVar.j);
        this.b.j <<= 1;
    }

    @Override // com.oplus.aiunit.vision.ba8
    public final void onSuccess(Object obj) {
        this.b.i();
        if (!this.b.b().o(cuq.H0)) {
            this.b.i = false;
            this.b.A0();
            this.b.zzj().A().b("registerTriggerAsync ran. uri", this.a.zza);
            return;
        }
        SparseArray<Long> sparseArrayF = this.b.e().F();
        zzmu zzmuVar = this.a;
        sparseArrayF.put(zzmuVar.zzc, Long.valueOf(zzmuVar.zzb));
        this.b.e().q(sparseArrayF);
        this.b.i = false;
        this.b.j = 1;
        this.b.zzj().A().b("Successfully registered trigger URI", this.a.zza);
        this.b.A0();
    }
}
