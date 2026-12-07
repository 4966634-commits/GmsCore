package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzgfm implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzgfm(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzgfm zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzgfm(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzgfl zzb() {
        return new zzgfl((zzbjd) this.zza.zzb(), (zzbjj) this.zzb.zzb(), zzbmt.zzc());
    }
}
