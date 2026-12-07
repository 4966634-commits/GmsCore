package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageClient;

/* loaded from: classes3.dex */
public final class zzblp implements zzjsm {
    private final zzjss zza;

    private zzblp(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzblp zza(zzjss zzjssVar) {
        return new zzblp(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzblo((MessageClient) this.zza.zzb());
    }
}
