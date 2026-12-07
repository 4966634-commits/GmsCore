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

/* loaded from: classes3.dex */
final class zzdus extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzduw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdus(zzduw zzduwVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzduwVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdus(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdus) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzduw zzduwVar = this.zzb;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new zzdur(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.transformLatest(zzduwVar.zzm, new zzduo(null, zzduwVar))), new zzdum(zzduwVar, null))));
            zzdun zzdunVar = new zzdun(zzduwVar);
            this.zza = 1;
            if (flowDistinctUntilChanged.collect(zzdunVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
