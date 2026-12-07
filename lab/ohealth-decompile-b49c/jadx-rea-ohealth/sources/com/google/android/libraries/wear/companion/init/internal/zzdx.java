package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzbzb;
import com.google.android.gms.internal.wear_companion.zzfse;
import com.google.android.libraries.wear.companion.proxy.service.WearProxyService;

/* loaded from: classes4.dex */
final class zzdx implements com.google.android.libraries.wear.companion.proxy.service.zzd {
    private final zzbg zza;
    private final zzdx zzb = this;

    public zzdx(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        WearProxyService wearProxyService = (WearProxyService) obj;
        wearProxyService.zzb = zzbmt.zzc();
        zzbg zzbgVar = this.zza;
        wearProxyService.zzc = (zzbpj) zzbgVar.zzx.zzb();
        wearProxyService.zzi = zzbgVar.zzb();
        wearProxyService.zzd = (zzbzb) zzbgVar.zzaw.zzb();
        wearProxyService.zze = (zzfse) zzbgVar.zzfj.zzb();
        wearProxyService.zzf = (com.google.android.libraries.wear.companion.watch.impl.zzbr) zzbgVar.zzbt.zzb();
    }
}
