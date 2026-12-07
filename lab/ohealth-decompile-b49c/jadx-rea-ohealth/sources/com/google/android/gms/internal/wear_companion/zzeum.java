package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes3.dex */
public final class zzeum implements zzjsm {
    private final zzjss zza;

    private zzeum(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzeum zzc(zzjss zzjssVar) {
        return new zzeum(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Flow zzb() {
        zzeud impl = ((zzeul) this.zza).zzb();
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
