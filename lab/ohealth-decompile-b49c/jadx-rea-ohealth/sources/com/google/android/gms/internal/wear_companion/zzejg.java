package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzejg implements Flow {
    final /* synthetic */ Flow zza;
    final /* synthetic */ List zzb;
    final /* synthetic */ zzejm zzc;

    public zzejg(Flow flow, List list, zzejm zzejmVar) {
        this.zza = flow;
        this.zzb = list;
        this.zzc = zzejmVar;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Object objCollect = this.zza.collect(new zzejf(flowCollector, this.zzb, this.zzc), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
