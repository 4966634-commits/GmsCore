package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzcgz implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzcgz(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzcgz zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzcgz(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcgy zzb() {
        return new zzcgy((zzdsw) this.zza.zzb(), ((com.google.android.libraries.wear.companion.init.internal.zzc) this.zzb).zza(), ((zzdrm) this.zzc).zzb());
    }
}
