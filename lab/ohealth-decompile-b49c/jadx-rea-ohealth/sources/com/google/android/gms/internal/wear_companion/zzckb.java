package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes3.dex */
public final class zzckb {
    @SuppressLint({"GlobalCoroutineDispatchers"})
    public static final CoroutineScope zza(CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(context).plus(SupervisorKt.SupervisorJob((Job) context.get(Job.INSTANCE))));
    }
}
