package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzgej implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;

    private zzgej(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
    }

    public static zzgej zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5) {
        return new zzgej(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzgeh zzb() {
        return new zzgeh((Context) this.zza.zzb(), (zzbjd) this.zzb.zzb(), (zzbjj) this.zzc.zzb(), zzbmt.zzc(), ((com.google.android.libraries.wear.companion.init.internal.zzjd) this.zze).zza());
    }
}
