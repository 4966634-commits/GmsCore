package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzfys;
import com.google.android.gms.internal.wear_companion.zzfyx;
import com.google.android.gms.internal.wear_companion.zzfza;

/* loaded from: classes4.dex */
final class zzk implements zzfys {
    private final zzbg zza;
    private final zzk zzb = this;

    public zzk(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzfyx zzfyxVar = (zzfyx) obj;
        zzfyxVar.zza = zzbmu.zzd(zzbmt.zzc());
        zzbg zzbgVar = this.zza;
        zzfyxVar.zzb = (Context) zzbgVar.zzf.zzb();
        zzfyxVar.zzc = zzfza.zza((Context) zzbgVar.zzf.zzb());
    }
}
