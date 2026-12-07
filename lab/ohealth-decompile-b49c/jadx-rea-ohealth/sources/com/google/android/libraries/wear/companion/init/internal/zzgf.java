package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzfrm;
import com.google.android.gms.internal.wear_companion.zzfro;
import com.google.android.gms.internal.wear_companion.zzhxi;

/* loaded from: classes4.dex */
final class zzgf implements zzfrm {
    private final zzhv zza;
    private final zzgf zzb = this;

    public zzgf(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhv zzhvVar = this.zza;
        zzfro zzfroVar = (zzfro) obj;
        zzfroVar.zzb = (zzhxi) zzhvVar.zzcM.zzb();
        zzfroVar.zzc = zzhvVar.zzf();
        zzfroVar.zzd = zzbmu.zzd(zzbmt.zzc());
    }
}
