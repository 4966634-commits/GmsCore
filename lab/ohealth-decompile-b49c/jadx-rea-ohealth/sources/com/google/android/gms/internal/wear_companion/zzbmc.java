package com.google.android.gms.internal.wear_companion;

import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "Inject @DefaultDispatcher defaultDispatcher: CoroutineDispatcher instead")
/* loaded from: classes3.dex */
public final class zzbmc {
    private final CoroutineDispatcher zza;

    public zzbmc(CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.zza = dispatcher;
    }

    public final CoroutineDispatcher zza() {
        return this.zza;
    }
}
