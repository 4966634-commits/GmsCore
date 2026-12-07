package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbkz;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.libraries.wear.companion.remoteintent.service.OpenRemoteIntentService;
import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes4.dex */
final class zzgd implements com.google.android.libraries.wear.companion.remoteintent.service.zzc {
    private final zzhv zza;
    private final zzgd zzb = this;

    public zzgd(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhv zzhvVar = this.zza;
        OpenRemoteIntentService openRemoteIntentService = (OpenRemoteIntentService) obj;
        openRemoteIntentService.zzb = (zzbla) zzhvVar.zzaT.zzb();
        openRemoteIntentService.zzc = (zzbkz) zzhvVar.zzaS.zzb();
        openRemoteIntentService.zzd = zzbmu.zzd(zzbmt.zzc());
        openRemoteIntentService.zze = zzhvVar.zzc();
        openRemoteIntentService.zzf = (WatchApi) zzhvVar.zzcM.zzb();
    }
}
