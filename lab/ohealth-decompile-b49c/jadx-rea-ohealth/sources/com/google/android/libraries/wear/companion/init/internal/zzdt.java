package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzhwn;
import com.google.android.gms.internal.wear_companion.zzhwq;

/* loaded from: classes4.dex */
final class zzdt implements zzhwn {
    private final zzbg zza;
    private final zzdt zzb = this;

    public zzdt(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhwq zzhwqVar = (zzhwq) obj;
        zzbg zzbgVar = this.zza;
        zzhwqVar.zza = (zzbjd) zzbgVar.zze.zzb();
        zzhwqVar.zzb = (zzbjj) zzbgVar.zzF.zzb();
        zzhwqVar.zzc = zzbmu.zzd(zzbmt.zzc());
    }
}
