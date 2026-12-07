package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbin;
import com.google.android.gms.internal.wear_companion.zzcri;
import com.google.android.gms.internal.wear_companion.zzjss;
import com.google.android.gms.internal.wear_companion.zzjsu;
import com.google.android.gms.internal.wear_companion.zzjsv;
import com.google.android.libraries.wear.companion.communication.wearable.wls.AppProcessWearableListenerService;

/* loaded from: classes4.dex */
final class zzi implements com.google.android.libraries.wear.companion.communication.wearable.wls.zzb {
    final zzjss zza;
    final zzjss zzb;
    private final zzbg zzc;
    private final zzi zzd = this;

    public zzi(zzbg zzbgVar) {
        this.zzc = zzbgVar;
        zzjsu zzjsuVarZza = zzjsv.zza(3, 0);
        zzjsuVarZza.zza(zzbgVar.zzfp);
        zzjsuVarZza.zza(zzbgVar.zzfq);
        zzjsuVarZza.zza(zzbgVar.zzfr);
        zzjsv zzjsvVarZzb = zzjsuVarZza.zzb();
        this.zza = zzjsvVarZzb;
        this.zzb = zzcri.zzc(zzjsvVarZzb, zzbgVar.zzg);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        AppProcessWearableListenerService appProcessWearableListenerService = (AppProcessWearableListenerService) obj;
        appProcessWearableListenerService.zza = (zzbin) this.zzc.zzG.zzb();
        appProcessWearableListenerService.zzb = this.zzb;
    }
}
