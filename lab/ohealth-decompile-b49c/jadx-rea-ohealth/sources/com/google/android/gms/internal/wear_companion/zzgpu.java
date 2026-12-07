package com.google.android.gms.internal.wear_companion;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes3.dex */
public final class zzgpu {
    public static final zzgpt zza(SharedFlow sharedFlow) {
        Intrinsics.checkNotNullParameter(sharedFlow, "<this>");
        return (zzgpt) CollectionsKt.lastOrNull(sharedFlow.getReplayCache());
    }
}
