package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzbmr;
import com.google.android.gms.internal.wear_companion.zziko;
import com.google.android.gms.internal.wear_companion.zzilb;
import com.google.android.gms.internal.wear_companion.zzilr;
import com.google.android.gms.internal.wear_companion.zzilt;
import com.google.android.gms.internal.wear_companion.zzilx;

/* loaded from: classes4.dex */
final class zzcv implements zzilb {
    private final zzbg zza;
    private final zzcv zzb = this;

    public zzcv(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzilr zzilrVar = (zzilr) obj;
        zzbg zzbgVar = this.zza;
        zzilrVar.zza = (Context) zzbgVar.zzf.zzb();
        zzilrVar.zzb = (zzbjd) zzbgVar.zze.zzb();
        zzilrVar.zzc = (zzbla) zzbgVar.zzc.zzb();
        zzilrVar.zzd = (zzbjj) zzbgVar.zzF.zzb();
        zzilrVar.zze = zzbmr.zzd(zzbmq.zzc());
        zzilrVar.zzf = new zzilt();
        zzilrVar.zzh = new zzilx();
        zzilrVar.zzi = new zziko();
        zzilrVar.zzg = zzbgVar.zzn();
    }
}
