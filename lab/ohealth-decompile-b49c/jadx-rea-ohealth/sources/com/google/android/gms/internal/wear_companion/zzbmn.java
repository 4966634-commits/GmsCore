package com.google.android.gms.internal.wear_companion;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes3.dex */
public final class zzbmn implements zzjsm {
    public static zzbmn zza() {
        return zzbmm.zza;
    }

    public static CoroutineDispatcher zzc() {
        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
        zzjsr.zzb(coroutineDispatcher);
        return coroutineDispatcher;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzc();
    }
}
