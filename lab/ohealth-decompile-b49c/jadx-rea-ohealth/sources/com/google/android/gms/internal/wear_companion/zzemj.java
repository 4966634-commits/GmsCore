package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageClient;

/* loaded from: classes3.dex */
public final class zzemj implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzemj(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzemj zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzemj(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzemi(zzbmq.zzc(), (zzeng) this.zzb.zzb(), (MessageClient) this.zzc.zzb());
    }
}
