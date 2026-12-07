package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzbmj extends RuntimeException {
    private final Object zza;

    public zzbmj(Object failure) {
        Intrinsics.checkNotNullParameter(failure, "failure");
        this.zza = failure;
    }

    public final Object zza() {
        return this.zza;
    }
}
