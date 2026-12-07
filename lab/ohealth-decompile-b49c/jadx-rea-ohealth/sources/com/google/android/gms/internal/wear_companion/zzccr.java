package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzccr implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzccr(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzccr zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzccr(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzccp zzb() {
        return new zzccp(((zzcbt) this.zza).zzb(), (zzcbk) this.zzb.zzb());
    }
}
