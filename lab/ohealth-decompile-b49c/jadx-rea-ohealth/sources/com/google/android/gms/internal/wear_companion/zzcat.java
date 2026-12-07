package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.DataClient;
import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes3.dex */
public final class zzcat implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;
    private final zzjss zzg;
    private final zzjss zzh;
    private final zzjss zzi;
    private final zzjss zzj;
    private final zzjss zzk;

    private zzcat(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8, zzjss zzjssVar9, zzjss zzjssVar10, zzjss zzjssVar11) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
        this.zzf = zzjssVar6;
        this.zzg = zzjssVar7;
        this.zzh = zzjssVar8;
        this.zzi = zzjssVar9;
        this.zzj = zzjssVar10;
        this.zzk = zzjssVar11;
    }

    public static zzcat zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8, zzjss zzjssVar9, zzjss zzjssVar10, zzjss zzjssVar11) {
        return new zzcat(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6, zzjssVar7, zzjssVar8, zzjssVar9, zzjssVar10, zzjssVar11);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzcas((zzbla) this.zza.zzb(), (zzbjd) this.zzb.zzb(), (DataClient) this.zzc.zzb(), (Context) this.zzd.zzb(), ((zzbmr) this.zze).zzb(), (zzcbb) this.zzf.zzb(), zzbmt.zzc(), (zzdsw) this.zzh.zzb(), (WatchApi) this.zzi.zzb(), ((zzdrm) this.zzj).zzb(), ((zzcba) this.zzk).zzb());
    }
}
