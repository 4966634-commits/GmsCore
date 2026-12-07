package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
public final class zzfrx implements Flow {
    private final /* synthetic */ Flow zza;
    private final Object zzb;

    public zzfrx(zzfsb flow, Object obj) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.zza = new zzfrw(flow, obj);
        this.zzb = obj;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        return this.zza.collect(flowCollector, continuation);
    }

    public final StateFlow zza(CoroutineScope scope, SharingStarted started) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(started, "started");
        return FlowKt.stateIn(this, scope, started, this.zzb);
    }
}
