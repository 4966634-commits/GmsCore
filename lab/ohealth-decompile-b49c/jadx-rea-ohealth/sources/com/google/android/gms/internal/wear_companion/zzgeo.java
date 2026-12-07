package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzgeo implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;

    private zzgeo(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
    }

    public static zzgeo zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        return new zzgeo(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzgem zzb() {
        return new zzgem(((zzgfn) this.zza).zzb(), ((com.google.android.libraries.wear.companion.init.internal.zzc) this.zzb).zza(), ((com.google.android.libraries.wear.companion.init.internal.zzjd) this.zzc).zza(), zzbmt.zzc());
    }
}
