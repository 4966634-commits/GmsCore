package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzdjy;
import com.google.android.gms.internal.wear_companion.zzdks;
import com.google.android.gms.internal.wear_companion.zzdmg;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm.EsimFirebaseMessagingService;
import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes4.dex */
final class zzfl implements com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm.zzb {
    private final zzhv zza;
    private final zzfl zzb = this;

    public zzfl(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhv zzhvVar = this.zza;
        ((EsimFirebaseMessagingService) obj).zza = new zzdjy((WatchApi) zzhvVar.zzcM.zzb(), (zzdks) zzhvVar.zzco.zzb(), (zzdmg) zzhvVar.zzcp.zzb(), zzbmu.zzd(zzbmt.zzc()));
    }
}
