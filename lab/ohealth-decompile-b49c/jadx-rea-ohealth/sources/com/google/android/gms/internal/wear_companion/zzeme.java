package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzeme implements Flow {
    final /* synthetic */ Flow zza;
    final /* synthetic */ zzemi zzb;
    final /* synthetic */ zzaal zzc;
    final /* synthetic */ zzenb zzd;

    public zzeme(Flow flow, zzemi zzemiVar, zzaal zzaalVar, zzenb zzenbVar) {
        this.zza = flow;
        this.zzb = zzemiVar;
        this.zzc = zzaalVar;
        this.zzd = zzenbVar;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Object objCollect = this.zza.collect(new zzemd(flowCollector, this.zzb, this.zzc, this.zzd), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
