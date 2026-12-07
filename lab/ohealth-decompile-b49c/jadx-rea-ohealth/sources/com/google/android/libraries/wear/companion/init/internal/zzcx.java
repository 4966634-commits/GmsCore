package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbkz;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzdtp;
import com.google.android.gms.internal.wear_companion.zzfzp;
import com.google.android.gms.internal.wear_companion.zzfzu;
import com.google.android.libraries.wear.protogen.manager.a;

/* loaded from: classes4.dex */
final class zzcx implements zzfzp {
    private final zzbg zza;
    private final zzcx zzb = this;

    public zzcx(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzbg zzbgVar = this.zza;
        zzfzu zzfzuVar = (zzfzu) obj;
        zzfzuVar.zza = new zzdtp((zzbkz) zzbgVar.zzB.zzb(), (zzbla) zzbgVar.zzc.zzb(), zzbmt.zzc(), (zzbjd) zzbgVar.zze.zzb());
        zzfzuVar.zzb = zzbmu.zzd(zzbmt.zzc());
        zzfzuVar.zzc = (a) zzbgVar.zzS.zzb();
    }
}
