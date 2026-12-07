package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzbhg;
import com.google.android.gms.internal.wear_companion.zzdbo;
import com.google.android.gms.internal.wear_companion.zzdbp;
import com.google.android.gms.internal.wear_companion.zzdbs;

/* loaded from: classes4.dex */
final class zzgb implements zzdbo {
    private final zzhv zza;
    private final zzgb zzb = this;

    public zzgb(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhv zzhvVar = this.zza;
        zzdbp zzdbpVar = (zzdbp) obj;
        zzdbpVar.zzb = (zzbhg) zzhvVar.zzav.zzb();
        zzdbpVar.zzc = new zzdbs((Context) zzhvVar.zzau.zzb());
    }
}
