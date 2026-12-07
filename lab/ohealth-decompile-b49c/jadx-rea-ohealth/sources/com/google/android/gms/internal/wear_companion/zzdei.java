package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzdei implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzdei(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzdei zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzdei(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzdeh(((zzcrv) this.zza).zzb(), (zzdjm) this.zzb.zzb());
    }
}
