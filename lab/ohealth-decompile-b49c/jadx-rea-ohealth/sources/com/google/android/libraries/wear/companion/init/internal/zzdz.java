package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzhxw;
import com.google.android.gms.internal.wear_companion.zzhxz;

/* loaded from: classes4.dex */
final class zzdz implements zzhxw {
    private final zzbg zza;
    private final zzdz zzb = this;

    public zzdz(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhxz zzhxzVar = (zzhxz) obj;
        zzbg zzbgVar = this.zza;
        zzhxzVar.zza = (zzbjd) zzbgVar.zze.zzb();
        zzhxzVar.zzb = (zzbjj) zzbgVar.zzF.zzb();
        zzhxzVar.zzc = zzbmu.zzd(zzbmt.zzc());
    }
}
