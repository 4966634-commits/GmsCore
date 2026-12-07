package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;

/* loaded from: classes3.dex */
final class zzica {
    private final int zza;
    private final zzash zzb;
    private final CompletableDeferred zzc;

    public zzica(int i, zzash request, CompletableDeferred response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        this.zza = i;
        this.zzb = request;
        this.zzc = response;
    }

    public final int zza() {
        return this.zza;
    }

    public final zzash zzb() {
        return this.zzb;
    }

    public final CompletableDeferred zzc() {
        return this.zzc;
    }
}
