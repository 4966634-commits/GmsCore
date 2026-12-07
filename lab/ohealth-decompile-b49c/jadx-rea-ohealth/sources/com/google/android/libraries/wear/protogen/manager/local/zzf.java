package com.google.android.libraries.wear.protogen.manager.local;

import com.google.android.gms.internal.wear_companion.zzbpg;
import com.oplus.aiunit.vision.far;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes4.dex */
final class zzf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Flow zzb;
    final /* synthetic */ zzbpg zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzf(Flow flow, zzbpg zzbpgVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = flow;
        this.zzc = zzbpgVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzf(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            Flow flow = this.zzb;
            zzbpg zzbpgVar = this.zzc;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(flow);
            far farVar = new far(zzbpgVar);
            this.zza = 1;
            if (flowDistinctUntilChanged.collect(farVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
