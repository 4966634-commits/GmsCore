package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzdjy;
import com.google.android.gms.internal.wear_companion.zzdks;
import com.google.android.gms.internal.wear_companion.zzdmg;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm.EsimFirebaseMessagingService;
import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes4.dex */
final class zzcd implements com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm.zzb {
    private final zzbg zza;
    private final zzcd zzb = this;

    public zzcd(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzbg zzbgVar = this.zza;
        ((EsimFirebaseMessagingService) obj).zza = new zzdjy((WatchApi) zzbgVar.zzbt.zzb(), (zzdks) zzbgVar.zzaV.zzb(), (zzdmg) zzbgVar.zzaW.zzb(), zzbmu.zzd(zzbmt.zzc()));
    }
}
