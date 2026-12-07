package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbkx implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzbkx(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzbkx zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzbkx(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzbkv((zzbin) this.zza.zzb(), (zzbjd) this.zzb.zzb());
    }
}
