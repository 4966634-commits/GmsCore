package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
final class zzbyl extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ StateFlow zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbyl(StateFlow stateFlow, Continuation continuation) {
        super(2, continuation);
        this.zzb = stateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbyl(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbyl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        StateFlow stateFlow = this.zzb;
        zzbyk zzbykVar = new zzbyk(null);
        this.zza = 1;
        Object objFirst = FlowKt.first(stateFlow, zzbykVar, this);
        return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
    }
}
