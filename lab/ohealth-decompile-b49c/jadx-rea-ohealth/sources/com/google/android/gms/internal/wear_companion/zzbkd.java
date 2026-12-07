package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataClient;

/* loaded from: classes3.dex */
public final class zzbkd implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzbkd(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzbkd zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzbkd(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzbkc((DataClient) this.zza.zzb(), zzbmq.zzc());
    }
}
