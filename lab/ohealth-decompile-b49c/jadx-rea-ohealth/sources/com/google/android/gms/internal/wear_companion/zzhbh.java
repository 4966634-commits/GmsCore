package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzhbh implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzhbh(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzhbh zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzhbh(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzhbf(((zzbmu) this.zza).zzb(), (zzbla) this.zzb.zzb(), (zzbkz) this.zzc.zzb());
    }
}
