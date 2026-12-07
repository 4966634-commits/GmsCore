package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep;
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
final class zzhkc extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhks zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhkc(zzhks zzhksVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhksVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhkc(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhkc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            Flow<RestoreSetupStep.Status> flow = this.zzb.getStatus().toFlow();
            zzhkb zzhkbVar = new zzhkb(null);
            this.zza = 1;
            if (FlowKt.first(flow, zzhkbVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.zzb.zzp(zzbpp.zzc);
        return Unit.INSTANCE;
    }
}
