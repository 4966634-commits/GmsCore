package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.NodeClient;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzeud implements Flow {
    private final /* synthetic */ Flow zza;

    public zzeud(NodeClient nodeClient, zzbjd dataClientReader, zzbjj registerableDataClient) {
        Intrinsics.checkNotNullParameter(nodeClient, "nodeClient");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        this.zza = FlowKt.combine(FlowKt.conflate(FlowKt.callbackFlow(new zzeug(nodeClient, null))), FlowKt.conflate(FlowKt.callbackFlow(new zzeuk(registerableDataClient, dataClientReader, null))), new zzeuc(null));
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        return this.zza.collect(flowCollector, continuation);
    }
}
