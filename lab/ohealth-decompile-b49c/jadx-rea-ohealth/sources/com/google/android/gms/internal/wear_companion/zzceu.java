package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes3.dex */
public final class zzceu implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;
    private final zzjss zzg;

    private zzceu(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
        this.zzf = zzjssVar6;
        this.zzg = zzjssVar7;
    }

    public static zzceu zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7) {
        return new zzceu(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6, zzjssVar7);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzcet((Context) this.zza.zzb(), ((zzcgf) this.zzb).zzb(), (zzcgg) this.zzc.zzb(), zzbmt.zzc(), (zzcrp) this.zze.zzb(), (WatchApi) this.zzf.zzb(), (zzcga) this.zzg.zzb());
    }
}
