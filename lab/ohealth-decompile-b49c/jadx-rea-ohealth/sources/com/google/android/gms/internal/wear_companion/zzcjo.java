package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* loaded from: classes3.dex */
public final class zzcjo {
    public static final SingleValueStream zza(Deferred deferred, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(deferred, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return new zzcjt(deferred, coroutineContext);
    }

    public static final ValueStream zzc(Flow flow, SharingStarted sharing, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(sharing, "sharing");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return new zzcjz(flow, coroutineContext, sharing);
    }

    public static final ValueStream zze(MutableSharedFlow mutableSharedFlow, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(mutableSharedFlow, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return new zzcjz(mutableSharedFlow, coroutineContext, SharingStarted.INSTANCE.getEagerly());
    }
}
