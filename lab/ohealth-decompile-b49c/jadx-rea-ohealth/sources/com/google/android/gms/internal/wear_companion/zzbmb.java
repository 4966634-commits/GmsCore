package com.google.android.gms.internal.wear_companion;

import java.io.Closeable;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzbmb {
    public static final Object zza(Closeable closeable, CoroutineContext coroutineContext, Function0 function0, Continuation continuation) {
        return BuildersKt.withContext(coroutineContext, new zzbma(function0, closeable, null), continuation);
    }

    public static final String zzb(Job job) {
        Intrinsics.checkNotNullParameter(job, "<this>");
        return job.isActive() ? "Active" : job.isCompleted() ? job.isCancelled() ? "Cancelled" : "Completed" : job.isCancelled() ? "Cancelling" : "New";
    }

    public static final void zzc(CancellableContinuation cancellableContinuation, Object obj) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        if (cancellableContinuation.isActive()) {
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(obj));
        }
    }
}
