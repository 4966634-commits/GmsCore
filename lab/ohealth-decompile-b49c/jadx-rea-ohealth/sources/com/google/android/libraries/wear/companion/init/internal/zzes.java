package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzdsw;
import com.google.android.gms.internal.wear_companion.zzfze;
import com.google.android.gms.internal.wear_companion.zzfzi;

/* loaded from: classes4.dex */
final class zzes implements zzfze {
    private final zzhv zza;
    private final zzes zzb = this;

    public zzes(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzfzi zzfziVar = (zzfzi) obj;
        zzhv zzhvVar = this.zza;
        zzfziVar.zza = zzhvVar.zzv();
        zzfziVar.zzb = (zzdsw) zzhvVar.zzaD.zzb();
        zzfziVar.zzc = zzc.zzd(zzhvVar.zzA());
    }
}
