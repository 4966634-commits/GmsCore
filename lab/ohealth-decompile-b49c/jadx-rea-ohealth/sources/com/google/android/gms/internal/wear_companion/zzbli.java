package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageClient;

/* loaded from: classes3.dex */
public final class zzbli implements zzjsm {
    private final zzjss zza;

    private zzbli(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbli zza(zzjss zzjssVar) {
        return new zzbli(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzblh((MessageClient) this.zza.zzb());
    }
}
