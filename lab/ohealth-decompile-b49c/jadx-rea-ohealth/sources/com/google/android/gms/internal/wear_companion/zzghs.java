package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzghs implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzghs(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzghs zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzghs(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzghr(((zzcqy) this.zza).zzb(), (zzgzz) this.zzb.zzb());
    }
}
