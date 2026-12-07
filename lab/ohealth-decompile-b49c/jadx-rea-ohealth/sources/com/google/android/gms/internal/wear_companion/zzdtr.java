package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzdtr implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;

    private zzdtr(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
    }

    public static zzdtr zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        return new zzdtr(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdtp zzb() {
        return new zzdtp((zzbkz) this.zza.zzb(), (zzbla) this.zzb.zzb(), zzbmt.zzc(), (zzbjd) this.zzd.zzb());
    }
}
