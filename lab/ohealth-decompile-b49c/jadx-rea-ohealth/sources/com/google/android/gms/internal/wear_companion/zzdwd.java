package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzdwd extends SuspendLambda implements Function3 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzdwk zzc;
    final /* synthetic */ zzeku zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdwd(Continuation continuation, zzdwk zzdwkVar, zzeku zzekuVar) {
        super(3, continuation);
        this.zzc = zzdwkVar;
        this.zzd = zzekuVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzdwd zzdwdVar = new zzdwd((Continuation) obj3, this.zzc, this.zzd);
        zzdwdVar.zze = (FlowCollector) obj;
        zzdwdVar.zzb = obj2;
        return zzdwdVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            FlowCollector flowCollector = (FlowCollector) this.zze;
            zzekp zzekpVar = (zzekp) this.zzb;
            Flow flowFlowOf = zzekpVar == null ? FlowKt.flowOf(zzeal.zza) : FlowKt.flow(new zzdwb(zzekpVar, this.zzc, this.zzd, null));
            this.zza = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
