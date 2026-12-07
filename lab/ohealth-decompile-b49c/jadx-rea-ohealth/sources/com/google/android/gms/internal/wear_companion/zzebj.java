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
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
final class zzebj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzebk zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzebj(zzebk zzebkVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzebkVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzebj zzebjVar = new zzebj(this.zzb, continuation);
        zzebjVar.zzc = obj;
        return zzebjVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzebj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzebk zzebkVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            zzebkVar = (zzebk) this.zzc;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.zzc;
            zzebk zzebkVar2 = this.zzb;
            zzebkVar2.zzh("#initialize()");
            Flow flowOnCompletion = FlowKt.onCompletion(zzekc.zza.zza(zzebkVar2.zzb, new zzebf(zzebkVar2, null), new zzebh(zzebkVar2, coroutineScope, null)), new zzebi(zzebkVar2, null));
            this.zzc = zzebkVar2;
            this.zza = 1;
            obj = FlowKt.stateIn(flowOnCompletion, coroutineScope, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzebkVar = zzebkVar2;
        }
        zzebkVar.zzd = (StateFlow) obj;
        return Unit.INSTANCE;
    }
}
