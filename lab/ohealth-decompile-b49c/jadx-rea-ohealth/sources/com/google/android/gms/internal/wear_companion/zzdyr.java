package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzdyr implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzdyr(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzdyr zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzdyr(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdyq zzb() {
        return new zzdyq((zzeag) this.zza.zzb(), (zzbpj) this.zzb.zzb());
    }
}
