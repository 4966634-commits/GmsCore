package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzgbe implements FlowCollector {
    final /* synthetic */ ProducerScope zza;

    public zzgbe(ProducerScope producerScope) {
        this.zza = producerScope;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Object emit(zzgcx zzgcxVar, Continuation continuation) {
        Object objSend = this.zza.send(zzgcxVar.zzl(), continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }
}
