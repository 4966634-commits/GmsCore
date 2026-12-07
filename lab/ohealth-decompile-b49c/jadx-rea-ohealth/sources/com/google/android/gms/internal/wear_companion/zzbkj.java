package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataClient;

/* loaded from: classes3.dex */
public final class zzbkj implements zzjsm {
    private final zzjss zza;

    private zzbkj(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbkj zza(zzjss zzjssVar) {
        return new zzbkj(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzbki((DataClient) this.zza.zzb());
    }
}
