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
final class zzfx implements zzilb {
    private final zzhv zza;
    private final zzfx zzb = this;

    public zzfx(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhv zzhvVar = this.zza;
        zzilr zzilrVar = (zzilr) obj;
        zzilrVar.zza = (Context) zzhvVar.zzau.zzb();
        zzilrVar.zzb = (zzbjd) zzhvVar.zzaA.zzb();
        zzilrVar.zzc = (zzbla) zzhvVar.zzaT.zzb();
        zzilrVar.zzd = (zzbjj) zzhvVar.zzaX.zzb();
        zzilrVar.zze = zzbmr.zzd(zzbmq.zzc());
        zzilrVar.zzf = new zzilt();
        zzilrVar.zzh = new zzilx();
        zzilrVar.zzi = new zziko();
        zzilrVar.zzg = zzhvVar.zzc();
    }
}
