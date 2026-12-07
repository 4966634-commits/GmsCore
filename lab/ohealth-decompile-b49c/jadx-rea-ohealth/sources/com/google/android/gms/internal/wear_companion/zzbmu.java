package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzbmu implements zzjsm {
    private final zzjss zza;

    private zzbmu(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbmu zzc(zzjss zzjssVar) {
        return new zzbmu(zzjssVar);
    }

    public static zzbmi zzd(CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        return new zzbmi(mainDispatcher);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbmi zzb() {
        return zzd(zzbmt.zzc());
    }
}
