package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzcfk implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzcfk(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzcfk zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzcfk(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzcfi(((com.google.android.libraries.wear.companion.init.internal.zzix) this.zza).zza(), ((zzbmr) this.zzb).zzb());
    }
}
