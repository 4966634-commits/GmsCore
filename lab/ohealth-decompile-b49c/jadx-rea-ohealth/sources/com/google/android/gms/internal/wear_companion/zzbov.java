package com.google.android.gms.internal.wear_companion;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
public final class zzbov implements zzjth {
    final /* synthetic */ CancellableContinuation zza;

    public zzbov(CancellableContinuation cancellableContinuation) {
        this.zza = cancellableContinuation;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zza(zzjtj disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.zza.invokeOnCancellation(new zzbou(disposable));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zzb(Object t) {
        Intrinsics.checkNotNullParameter(t, "t");
        this.zza.resumeWith(Result.m4889constructorimpl(t));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zzc(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        CancellableContinuation cancellableContinuation = this.zza;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(error)));
    }
}
