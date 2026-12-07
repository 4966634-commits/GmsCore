package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzbmr implements zzjsm {
    private final zzjss zza;

    private zzbmr(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbmr zzc(zzjss zzjssVar) {
        return new zzbmr(zzjssVar);
    }

    public static zzbmh zzd(CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        return new zzbmh(ioDispatcher);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbmh zzb() {
        return zzd(zzbmq.zzc());
    }
}
