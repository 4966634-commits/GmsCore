package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.TelephonyClient;

/* loaded from: classes3.dex */
public final class zzcrt implements zzjsm {
    private final zzjss zza;

    private zzcrt(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcrt zza(zzjss zzjssVar) {
        return new zzcrt(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzcrs((TelephonyClient) this.zza.zzb());
    }
}
