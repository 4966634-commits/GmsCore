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
final class zzfz implements zzfzp {
    private final zzhv zza;
    private final zzfz zzb = this;

    public zzfz(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhv zzhvVar = this.zza;
        zzfzu zzfzuVar = (zzfzu) obj;
        zzfzuVar.zza = new zzdtp((zzbkz) zzhvVar.zzaS.zzb(), (zzbla) zzhvVar.zzaT.zzb(), zzbmt.zzc(), (zzbjd) zzhvVar.zzaA.zzb());
        zzfzuVar.zzb = zzbmu.zzd(zzbmt.zzc());
        zzfzuVar.zzc = (a) zzhvVar.zzbk.zzb();
    }
}
