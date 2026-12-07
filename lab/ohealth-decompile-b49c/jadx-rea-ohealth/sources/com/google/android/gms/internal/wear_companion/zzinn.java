package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzinn {
    private final CoroutineDispatcher zza;

    public zzinn(CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.zza = dispatcher;
    }

    public final CoroutineDispatcher zza() {
        return this.zza;
    }
}
