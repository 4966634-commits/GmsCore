package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzcua implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzcua(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzcua zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzcua(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzctz(((zzcqy) this.zza).zzb(), ((com.google.android.libraries.wear.companion.init.internal.zzc) this.zzb).zza());
    }
}
