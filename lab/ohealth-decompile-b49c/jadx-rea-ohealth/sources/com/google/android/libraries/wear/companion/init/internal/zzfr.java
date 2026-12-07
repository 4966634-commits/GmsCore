package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzdrc;
import com.google.android.gms.internal.wear_companion.zzdre;
import com.google.android.libraries.wear.companion.featurestates.FeatureStatesModel;

/* loaded from: classes4.dex */
final class zzfr implements zzdre {
    private final String zza;
    private final zzhv zzb;
    private final zzfr zzc = this;

    public zzfr(zzhv zzhvVar, String str) {
        this.zzb = zzhvVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdre
    public final FeatureStatesModel zza() {
        zzhv zzhvVar = this.zzb;
        return new zzdrc(this.zza, (zzbjj) zzhvVar.zzaX.zzb(), (zzbjd) zzhvVar.zzaA.zzb(), zzbmt.zzc());
    }
}
