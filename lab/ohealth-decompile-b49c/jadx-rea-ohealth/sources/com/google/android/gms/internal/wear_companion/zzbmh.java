package com.google.android.gms.internal.wear_companion;

import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "Inject `@BackgroundDispatcher` or `@BlockingDispatcher` instead. See: go/which-coroutinecontext")
/* loaded from: classes3.dex */
public final class zzbmh {
    private final CoroutineDispatcher zza;

    public zzbmh(CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.zza = dispatcher;
    }

    public final CoroutineDispatcher zza() {
        return this.zza;
    }
}
