package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzctu;

/* loaded from: classes4.dex */
final class zzdr implements com.google.android.libraries.wear.companion.companiondevicemanager.service.zzh {
    private final zzbg zza;
    private final zzdr zzb = this;

    public zzdr(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        com.google.android.libraries.wear.companion.companiondevicemanager.service.zzi zziVar = (com.google.android.libraries.wear.companion.companiondevicemanager.service.zzi) obj;
        zziVar.zza = zzbmq.zzc();
        zziVar.zzb = (zzctu) this.zza.zzeP.zzb();
    }
}
