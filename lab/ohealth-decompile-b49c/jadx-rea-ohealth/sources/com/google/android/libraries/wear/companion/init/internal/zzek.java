package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzfys;
import com.google.android.gms.internal.wear_companion.zzfyx;
import com.google.android.gms.internal.wear_companion.zzfza;
import com.google.android.gms.internal.wear_companion.zzjss;

/* loaded from: classes4.dex */
final class zzek implements zzfys {
    private final zzhv zza;
    private final zzek zzb = this;

    public zzek(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzfyx zzfyxVar = (zzfyx) obj;
        zzfyxVar.zza = zzbmu.zzd(zzbmt.zzc());
        zzjss zzjssVar = this.zza.zzau;
        zzfyxVar.zzb = (Context) zzjssVar.zzb();
        zzfyxVar.zzc = zzfza.zza((Context) zzjssVar.zzb());
    }
}
