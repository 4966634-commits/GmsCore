package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzgfb implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzgfb(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzgfb zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzgfb(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzgfa zzb() {
        return new zzgfa(((zzcyo) this.zza).zzb(), (zzbhg) this.zzb.zzb());
    }
}
