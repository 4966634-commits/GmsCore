package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzdrc;
import com.google.android.gms.internal.wear_companion.zzdre;
import com.google.android.libraries.wear.companion.featurestates.FeatureStatesModel;

/* loaded from: classes4.dex */
final class zzcj implements zzdre {
    private final String zza;
    private final zzbg zzb;
    private final zzcj zzc = this;

    public zzcj(zzbg zzbgVar, String str) {
        this.zzb = zzbgVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdre
    public final FeatureStatesModel zza() {
        zzbg zzbgVar = this.zzb;
        return new zzdrc(this.zza, (zzbjj) zzbgVar.zzF.zzb(), (zzbjd) zzbgVar.zze.zzb(), zzbmt.zzc());
    }
}
