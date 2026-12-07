package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataClient;

/* loaded from: classes3.dex */
public final class zzbkr implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzbkr(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzbkr zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzbkr(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzbkq((DataClient) this.zza.zzb(), (zzbjd) this.zzb.zzb());
    }
}
