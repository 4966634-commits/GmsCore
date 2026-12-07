package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzflc implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzflc(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzflc zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzflc(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzflb zzb() {
        return new zzflb(((zzcqy) this.zza).zzb(), (zzbuo) this.zzb.zzb());
    }
}
