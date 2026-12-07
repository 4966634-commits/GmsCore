package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzbhg;
import com.google.android.gms.internal.wear_companion.zzdbo;
import com.google.android.gms.internal.wear_companion.zzdbp;
import com.google.android.gms.internal.wear_companion.zzdbs;

/* loaded from: classes4.dex */
final class zzcz implements zzdbo {
    private final zzbg zza;
    private final zzcz zzb = this;

    public zzcz(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzdbp zzdbpVar = (zzdbp) obj;
        zzbg zzbgVar = this.zza;
        zzdbpVar.zzb = (zzbhg) zzbgVar.zzt.zzb();
        zzdbpVar.zzc = new zzdbs((Context) zzbgVar.zzf.zzb());
    }
}
