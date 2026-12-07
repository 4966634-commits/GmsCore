package com.google.android.gms.internal.wear_companion;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* loaded from: classes3.dex */
final class zzjyu implements Runnable {
    final /* synthetic */ Continuation zza;
    final /* synthetic */ Exception zzb;

    public zzjyu(Continuation continuation, Exception exc) {
        this.zza = continuation;
        this.zzb = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Continuation continuationIntercepted = IntrinsicsKt.intercepted(this.zza);
        Result.Companion companion = Result.INSTANCE;
        continuationIntercepted.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(this.zzb)));
    }
}
