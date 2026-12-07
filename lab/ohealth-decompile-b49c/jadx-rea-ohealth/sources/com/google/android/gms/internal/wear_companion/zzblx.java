package com.google.android.gms.internal.wear_companion;

import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Deprecated(message = "Do NOT use caller's scope. Use Dispatchers instead.")
/* loaded from: classes3.dex */
public final class zzblx {
    private final CoroutineScope zza;

    public zzblx(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.zza = scope;
    }

    public final CoroutineScope zza() {
        return this.zza;
    }
}
