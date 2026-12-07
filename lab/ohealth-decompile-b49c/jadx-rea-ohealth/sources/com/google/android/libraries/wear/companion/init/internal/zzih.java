package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzbzb;
import com.google.android.gms.internal.wear_companion.zzfse;
import com.google.android.libraries.wear.companion.proxy.service.WearProxyService;

/* loaded from: classes4.dex */
final class zzih implements com.google.android.libraries.wear.companion.proxy.service.zzd {
    private final zzhv zza;
    private final zzih zzb = this;

    public zzih(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        WearProxyService wearProxyService = (WearProxyService) obj;
        wearProxyService.zzb = zzbmt.zzc();
        zzhv zzhvVar = this.zza;
        wearProxyService.zzc = (zzbpj) zzhvVar.zzaN.zzb();
        wearProxyService.zzi = zzhvVar.zzC();
        wearProxyService.zzd = (zzbzb) zzhvVar.zzbP.zzb();
        wearProxyService.zze = (zzfse) zzhvVar.zzfy.zzb();
        wearProxyService.zzf = (com.google.android.libraries.wear.companion.watch.impl.zzbr) zzhvVar.zzcM.zzb();
    }
}
