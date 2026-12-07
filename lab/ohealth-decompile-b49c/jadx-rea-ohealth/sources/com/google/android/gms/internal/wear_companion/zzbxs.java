package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbxs {
    private final zzjss zza;
    private final zzjss zzb;

    private zzbxs(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzbxs zzb(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzbxs(zzjssVar, zzjssVar2);
    }

    public final zzbxr zza(String str) {
        return new zzbxr(zzbmt.zzc(), (zzbxx) this.zzb.zzb(), str);
    }
}
