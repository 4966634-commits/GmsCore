package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzegd implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;
    private final zzjss zzg;
    private final zzjss zzh;

    private zzegd(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
        this.zzf = zzjssVar6;
        this.zzg = zzjssVar7;
        this.zzh = zzjssVar8;
    }

    public static zzegd zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8) {
        return new zzegd(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6, zzjssVar7, zzjssVar8);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeeq zzb() {
        return new zzeeq(zzbmt.zzc(), (Context) this.zzb.zzb(), ((zzeed) this.zzc).zzb(), ((zzejw) this.zzd).zzb(), (zzbhg) this.zze.zzb(), (zzekj) this.zzf.zzb(), ((zzegi) this.zzg).zzb(), ((zzehg) this.zzh).zzb());
    }
}
