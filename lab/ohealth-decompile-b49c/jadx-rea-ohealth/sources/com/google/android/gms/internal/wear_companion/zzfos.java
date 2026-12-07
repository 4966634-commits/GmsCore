package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.pay.PayClient;

/* loaded from: classes3.dex */
public final class zzfos implements zzjsm {
    private final zzjss zza;

    private zzfos(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfos zza(zzjss zzjssVar) {
        return new zzfos(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzfor((PayClient) this.zza.zzb());
    }
}
