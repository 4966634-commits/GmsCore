package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzhxw;
import com.google.android.gms.internal.wear_companion.zzhxz;

/* loaded from: classes4.dex */
final class zzij implements zzhxw {
    private final zzhv zza;
    private final zzij zzb = this;

    public zzij(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhv zzhvVar = this.zza;
        zzhxz zzhxzVar = (zzhxz) obj;
        zzhxzVar.zza = (zzbjd) zzhvVar.zzaA.zzb();
        zzhxzVar.zzb = (zzbjj) zzhvVar.zzaX.zzb();
        zzhxzVar.zzc = zzbmu.zzd(zzbmt.zzc());
    }
}
