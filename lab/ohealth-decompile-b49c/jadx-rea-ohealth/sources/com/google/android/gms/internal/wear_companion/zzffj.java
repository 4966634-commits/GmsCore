package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
final class zzffj implements zzjxu {
    final /* synthetic */ zzffl zza;

    public zzffj(zzffl zzfflVar) {
        this.zza = zzfflVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        try {
            if (zzkacVar.zzg()) {
                this.zza.zze();
                return;
            }
            OdsaLog.d("SAMSUNG - CNB Initial Response failed : : " + zzkacVar.zzd());
            this.zza.zzm(zzjxrVar, this, zzkacVar);
        } catch (NullPointerException e) {
            OdsaLog.d("SAMSUNG - CNB Initial Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.zzm(zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("SAMSUNG - CNB server connection failed : ".concat(String.valueOf(th.getMessage())));
        this.zza.zzm(zzjxrVar, this, null);
    }
}
