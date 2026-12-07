package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzcqu implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzcqu(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzcqu zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzcqu(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzcqt((zzgzz) this.zza.zzb(), ((zzgic) this.zzb).zzb());
    }
}
