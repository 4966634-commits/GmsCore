package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzctu;

/* loaded from: classes4.dex */
final class zzid implements com.google.android.libraries.wear.companion.companiondevicemanager.service.zzh {
    private final zzhv zza;
    private final zzid zzb = this;

    public zzid(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        com.google.android.libraries.wear.companion.companiondevicemanager.service.zzi zziVar = (com.google.android.libraries.wear.companion.companiondevicemanager.service.zzi) obj;
        zziVar.zza = zzbmq.zzc();
        zziVar.zzb = (zzctu) this.zza.zzdJ.zzb();
    }
}
