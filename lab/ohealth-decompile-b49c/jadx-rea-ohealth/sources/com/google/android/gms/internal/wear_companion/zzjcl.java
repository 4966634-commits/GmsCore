package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjcl extends zzjbm {
    final /* synthetic */ boolean zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzjal zzc;
    final /* synthetic */ zzjgu zzd;
    final /* synthetic */ zzjcm zze;
    private volatile zzjbm zzf;

    public zzjcl(zzjcm zzjcmVar, boolean z, boolean z2, zzjal zzjalVar, zzjgu zzjguVar) {
        this.zza = z;
        this.zzb = z2;
        this.zzc = zzjalVar;
        this.zzd = zzjguVar;
        Objects.requireNonNull(zzjcmVar);
        this.zze = zzjcmVar;
    }

    private final zzjbm zzc() {
        zzjbm zzjbmVar = this.zzf;
        if (zzjbmVar != null) {
            return zzjbmVar;
        }
        zzjbm zzjbmVarZzc = this.zzc.zzc(this.zze, this.zzd);
        this.zzf = zzjbmVarZzc;
        return zzjbmVarZzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final Object zza(zzjgw zzjgwVar) throws IOException {
        if (!this.zza) {
            return zzc().zza(zzjgwVar);
        }
        zzjgwVar.zzp();
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        if (this.zzb) {
            zzjgyVar.zzs();
        } else {
            zzc().zzb(zzjgyVar, obj);
        }
    }
}
