package com.google.android.gms.internal.wear_companion;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzbmt implements zzjsm {
    public static zzbmt zza() {
        return zzbms.zza;
    }

    public static CoroutineDispatcher zzc() {
        MainCoroutineDispatcher main = Dispatchers.getMain();
        zzjsr.zzb(main);
        return main;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzc();
    }
}
