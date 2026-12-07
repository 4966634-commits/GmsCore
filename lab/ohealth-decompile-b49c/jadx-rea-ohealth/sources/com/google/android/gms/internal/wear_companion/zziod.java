package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.bxr;

/* loaded from: classes3.dex */
public final class zziod implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zziod(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zziod zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zziod(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zziob zzb() {
        return new zziob((zzbjd) this.zza.zzb(), (zzbji) this.zzb.zzb(), ((bxr) this.zzc).zzb());
    }
}
