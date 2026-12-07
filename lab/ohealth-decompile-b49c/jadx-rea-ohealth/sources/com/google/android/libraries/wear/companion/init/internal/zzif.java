package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzhwn;
import com.google.android.gms.internal.wear_companion.zzhwq;

/* loaded from: classes4.dex */
final class zzif implements zzhwn {
    private final zzhv zza;
    private final zzif zzb = this;

    public zzif(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhv zzhvVar = this.zza;
        zzhwq zzhwqVar = (zzhwq) obj;
        zzhwqVar.zza = (zzbjd) zzhvVar.zzaA.zzb();
        zzhwqVar.zzb = (zzbjj) zzhvVar.zzaX.zzb();
        zzhwqVar.zzc = zzbmu.zzd(zzbmt.zzc());
    }
}
