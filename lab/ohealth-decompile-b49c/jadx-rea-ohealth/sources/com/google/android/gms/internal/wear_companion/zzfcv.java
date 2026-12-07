package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzfcv implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzfcv(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzfcv zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzfcv(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfcu zzb() {
        return new zzfcu(((zzcyo) this.zza).zzb(), (zzbhg) this.zzb.zzb());
    }
}
