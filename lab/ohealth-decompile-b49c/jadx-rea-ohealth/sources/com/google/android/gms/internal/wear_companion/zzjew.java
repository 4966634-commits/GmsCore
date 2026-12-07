package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class zzjew extends zzjeu {
    final zzjal zza;
    private final zzjaz zzb;
    private final zzjaq zzc;
    private final zzjgu zzd;
    private final zzjbn zze;
    private final zzjev zzf = new zzjev(this, null);
    private final boolean zzg;
    private volatile zzjbm zzh;

    public zzjew(zzjaz zzjazVar, zzjaq zzjaqVar, zzjal zzjalVar, zzjgu zzjguVar, zzjbn zzjbnVar, boolean z) {
        this.zzb = zzjazVar;
        this.zzc = zzjaqVar;
        this.zza = zzjalVar;
        this.zzd = zzjguVar;
        this.zze = zzjbnVar;
        this.zzg = z;
    }

    private final zzjbm zzc() {
        zzjbm zzjbmVar = this.zzh;
        if (zzjbmVar != null) {
            return zzjbmVar;
        }
        zzjbm zzjbmVarZzc = this.zza.zzc(this.zze, this.zzd);
        this.zzh = zzjbmVarZzc;
        return zzjbmVarZzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final Object zza(zzjgw zzjgwVar) throws zzjav, IOException {
        zzjaq zzjaqVar = this.zzc;
        if (zzjaqVar == null) {
            return zzc().zza(zzjgwVar);
        }
        zzjar zzjarVarZza = zzjdk.zza(zzjgwVar);
        if (this.zzg && (zzjarVarZza instanceof zzjat)) {
            return null;
        }
        zzjgu zzjguVar = this.zzd;
        return zzjaqVar.zza(zzjarVarZza, zzjguVar.zzb(), this.zzf);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        zzjaz zzjazVar = this.zzb;
        if (zzjazVar == null) {
            zzc().zzb(zzjgyVar, obj);
            return;
        }
        if (this.zzg && obj == null) {
            zzjgyVar.zzs();
            return;
        }
        zzjgu zzjguVar = this.zzd;
        ((zzjed) zzjgf.zzV).zzb(zzjgyVar, zzjazVar.zza(obj, zzjguVar.zzb(), this.zzf));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjeu
    public final zzjbm zzd() {
        return this.zzb != null ? this : zzc();
    }
}
