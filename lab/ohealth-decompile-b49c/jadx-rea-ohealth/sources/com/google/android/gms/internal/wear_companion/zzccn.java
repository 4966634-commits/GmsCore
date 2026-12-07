package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzccn implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzccn(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzccn zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzccn(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzccl zzb() {
        return new zzccl((zzbjd) this.zza.zzb(), (zzbji) this.zzb.zzb());
    }
}
