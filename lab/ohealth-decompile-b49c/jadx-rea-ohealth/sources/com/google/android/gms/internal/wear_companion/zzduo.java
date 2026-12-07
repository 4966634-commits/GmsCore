package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzduo extends SuspendLambda implements Function3 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzduw zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzduo(Continuation continuation, zzduw zzduwVar) {
        super(3, continuation);
        this.zzc = zzduwVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzduo zzduoVar = new zzduo((Continuation) obj3, this.zzc);
        zzduoVar.zzd = (FlowCollector) obj;
        zzduoVar.zzb = obj2;
        return zzduoVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            FlowCollector flowCollector = (FlowCollector) this.zzd;
            if (((Boolean) this.zzb).booleanValue()) {
                zzduw zzduwVar = this.zzc;
                flowFlowOf = FlowKt.onEach(zzduwVar.zze.zza(), new zzduk(zzduwVar, null));
            } else {
                flowFlowOf = FlowKt.flowOf(new zzeau(CollectionsKt.emptyList(), CollectionsKt.emptyList(), "Bridging disabled"));
            }
            this.zza = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
