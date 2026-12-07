package com.google.android.gms.internal.wear_companion;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes3.dex */
public final class zzbmq implements zzjsm {
    public static zzbmq zza() {
        return zzbmp.zza;
    }

    public static CoroutineDispatcher zzc() {
        CoroutineDispatcher io2 = Dispatchers.getIO();
        zzjsr.zzb(io2);
        return io2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzc();
    }
}
