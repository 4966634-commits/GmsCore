package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzhyh {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzhyh(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzhyh zzb(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzhyh(zzjssVar, zzjssVar2, zzjssVar3);
    }

    public final zzhyg zza(String str) {
        return new zzhyg(str, (zzbjd) this.zza.zzb(), (zzbjj) this.zzb.zzb(), zzbmt.zzc());
    }
}
