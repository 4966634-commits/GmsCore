package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbhg;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzbvf;
import com.google.android.gms.internal.wear_companion.zzbvt;
import com.google.android.gms.internal.wear_companion.zzcrn;
import com.google.android.gms.internal.wear_companion.zzdsw;

/* loaded from: classes4.dex */
final class zzef implements zzbvf {
    private final zzbg zza;
    private final zzef zzb = this;

    public zzef(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzbvt zzbvtVar = (zzbvt) obj;
        zzbvtVar.zza = zzbmu.zzd(zzbmt.zzc());
        zzbg zzbgVar = this.zza;
        zzbvtVar.zze = zzbgVar.zzb();
        zzbvtVar.zzb = zzbgVar.zzF();
        zzbvtVar.zzf = new zzcrn(zzbgVar.zzF(), zzbmt.zzc());
        zzbvtVar.zzc = (zzdsw) zzbgVar.zzi.zzb();
        zzbvtVar.zzd = zzc.zzd(zzbgVar.zzJ());
        zzbvtVar.zzg = (zzbhg) zzbgVar.zzt.zzb();
    }
}
