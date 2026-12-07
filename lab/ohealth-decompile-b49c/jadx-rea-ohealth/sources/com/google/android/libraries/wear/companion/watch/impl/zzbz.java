package com.google.android.libraries.wear.companion.watch.impl;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes4.dex */
public final class zzbz implements Flow {
    final /* synthetic */ Flow zza;
    final /* synthetic */ zzcp zzb;

    public zzbz(Flow flow, zzcp zzcpVar) {
        this.zza = flow;
        this.zzb = zzcpVar;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Object objCollect = this.zza.collect(new zzby(flowCollector, this.zzb), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
