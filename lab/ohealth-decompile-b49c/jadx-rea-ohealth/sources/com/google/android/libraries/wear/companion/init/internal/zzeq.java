package com.google.android.libraries.wear.companion.init.internal;

import android.content.ContentResolver;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzcec;
import com.google.android.gms.internal.wear_companion.zzcej;
import com.google.android.gms.internal.wear_companion.zzcgg;
import com.google.android.libraries.wear.companion.calling.service.BridgingInCallService;
import com.google.android.libraries.wear.protogen.manager.a;

/* loaded from: classes4.dex */
final class zzeq implements com.google.android.libraries.wear.companion.calling.service.zzd {
    private final zzhv zza;
    private final zzeq zzb = this;

    public zzeq(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        BridgingInCallService bridgingInCallService = (BridgingInCallService) obj;
        zzhv zzhvVar = this.zza;
        bridgingInCallService.zza = zzhvVar.zzi();
        bridgingInCallService.zzb = (zzcec) zzhvVar.zzdh.zzb();
        bridgingInCallService.zzc = new com.google.android.libraries.wear.companion.calling.service.zzl();
        bridgingInCallService.zzd = zzix.zzd(zzhvVar.zzz());
        bridgingInCallService.zze = (ContentResolver) zzhvVar.zzbK.zzb();
        bridgingInCallService.zzf = (zzcej) zzhvVar.zzdI.zzb();
        bridgingInCallService.zzg = zzbmu.zzd(zzbmt.zzc());
        bridgingInCallService.zzh = (a) zzhvVar.zzbk.zzb();
        bridgingInCallService.zzi = (zzcgg) zzhvVar.zzdb.zzb();
    }
}
