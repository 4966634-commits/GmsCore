package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes3.dex */
public final class zzbqs implements zzjsm {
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

    private zzbqs(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8, zzjss zzjssVar9, zzjss zzjssVar10) {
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
    }

    public static zzbqs zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8, zzjss zzjssVar9, zzjss zzjssVar10) {
        return new zzbqs(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6, zzjssVar7, zzjssVar8, zzjssVar9, zzjssVar10);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbqq zzb() {
        return new zzbqq(((zzbsq) this.zza).zzb(), ((zzbsg) this.zzb).zzb(), zzbmt.zzc(), ((zzdqv) this.zzd).zzb(), (zzbzb) this.zze.zzb(), (zzenu) this.zzf.zzb(), (zzbhg) this.zzg.zzb(), ((zzcvp) this.zzh).zzb(), (Context) this.zzi.zzb(), (WatchApi) this.zzj.zzb());
    }
}
