package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.MessageClient;

/* loaded from: classes3.dex */
public final class zzeli implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzeli(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzeli zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzeli(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzelh((Context) this.zza.zzb(), zzbmq.zzc(), (MessageClient) this.zzc.zzb());
    }
}
