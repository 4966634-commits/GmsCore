package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzcwr;
import com.google.android.gms.internal.wear_companion.zzcwv;

/* loaded from: classes4.dex */
final class zzbn implements zzcwr {
    private final zzbg zza;
    private final zzbn zzb = this;

    public zzbn(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzcwv zzcwvVar = (zzcwv) obj;
        zzbg zzbgVar = this.zza;
        zzcwvVar.zza = zzbgVar.zzw();
        zzcwvVar.zzb = zzbmu.zzd(zzbmt.zzc());
        zzcwvVar.zzc = zzc.zzd(zzbgVar.zzJ());
        zzcwvVar.zzd = zzbgVar.zzm();
    }
}
