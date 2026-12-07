package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzenp implements zzjsm {
    private final zzjss zza;

    private zzenp(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzenp zzc(zzjss zzjssVar) {
        return new zzenp(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeno zzb() {
        return new zzeno(((zzenm) this.zza).zzb());
    }
}
