package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes3.dex */
final class zzgdl extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzgdn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgdl(zzgdn zzgdnVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgdnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgdl(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgdl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzgdn zzgdnVar = this.zzb;
            Flow flowOnEach = FlowKt.onEach(FlowKt.transformLatest(zzgdnVar.zzd, new zzgdk(null, zzgdnVar)), new zzgdj(zzgdnVar, null));
            MutableStateFlow mutableStateFlowZzb = zzgdnVar.zzb();
            this.zza = 1;
            if (flowOnEach.collect(mutableStateFlowZzb, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
