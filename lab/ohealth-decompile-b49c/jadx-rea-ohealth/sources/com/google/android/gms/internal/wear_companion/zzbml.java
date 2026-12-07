package com.google.android.gms.internal.wear_companion;

import android.os.Handler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* loaded from: classes3.dex */
public final class zzbml implements zzjsm {
    public static zzbml zza() {
        return zzbmk.zza;
    }

    public static zzblx zzc() {
        return new zzblx(CoroutineScopeKt.CoroutineScope(HandlerDispatcherKt.from$default(new Handler(), null, 1, null)));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzc();
    }
}
