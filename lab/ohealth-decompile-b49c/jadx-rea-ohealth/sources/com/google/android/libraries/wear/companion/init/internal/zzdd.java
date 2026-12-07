package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzfri;
import com.google.android.gms.internal.wear_companion.zzfrm;
import com.google.android.gms.internal.wear_companion.zzfro;
import com.google.android.gms.internal.wear_companion.zzhxi;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;

/* loaded from: classes4.dex */
final class zzdd implements zzfrm {
    private final zzbg zza;
    private final zzdd zzb = this;

    public zzdd(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzbg zzbgVar = this.zza;
        zzfro zzfroVar = (zzfro) obj;
        zzfroVar.zzb = (zzhxi) zzbgVar.zzbt.zzb();
        zzfroVar.zzc = zzfri.zza((ISdkConfiguration) zzbgVar.zzj.zzb());
        zzfroVar.zzd = zzbmu.zzd(zzbmt.zzc());
    }
}
