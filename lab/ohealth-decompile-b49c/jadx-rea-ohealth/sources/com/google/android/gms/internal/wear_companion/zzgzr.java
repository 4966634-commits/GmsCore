package com.google.android.gms.internal.wear_companion;

import androidx.datastore.core.DataStore;

/* loaded from: classes3.dex */
public final class zzgzr implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;

    private zzgzr(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
    }

    public static zzgzr zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5) {
        return new zzgzr(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzgzq((zzhxs) this.zza.zzb(), ((zzbzn) this.zzb).zzb(), (DataStore) this.zzc.zzb(), ((zzdrm) this.zzd).zzb(), zzbmt.zzc());
    }
}
