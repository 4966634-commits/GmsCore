package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;

/* loaded from: classes3.dex */
public final class zzggy {
    private final String zza;
    private final zzajw zzb;
    private final CompletableDeferred zzc;

    public zzggy(String tag, zzajw message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.zza = tag;
        this.zzb = message;
        this.zzc = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    }

    public final String zza() {
        return this.zza;
    }

    public final zzajw zzb() {
        return this.zzb;
    }

    public final CompletableDeferred zzc() {
        return this.zzc;
    }

    public final Object zzd(Continuation continuation) {
        Object objAwait = this.zzc.await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }
}
