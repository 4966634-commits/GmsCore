package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzduj implements zzjsm {
    private final zzjss zza;

    private zzduj(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzduj zzc(zzjss zzjssVar) {
        return new zzduj(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdui zzb() {
        return new zzdui(((zzekn) this.zza).zzb().longValue());
    }
}
