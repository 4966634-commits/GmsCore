package com.google.android.gms.internal.wear_companion;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes3.dex */
final class zzgbf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzgch zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgbf(zzgch zzgchVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgchVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgbf zzgbfVar = new zzgbf(this.zzb, continuation);
        zzgbfVar.zzc = obj;
        return zzgbfVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgbf) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            ProducerScope producerScope = (ProducerScope) this.zzc;
            zzgch zzgchVar = this.zzb;
            BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new zzgbd(zzgchVar, null), 3, null);
            MutableSharedFlow mutableSharedFlow = zzgchVar.zzq;
            zzgbe zzgbeVar = new zzgbe(producerScope);
            this.zza = 1;
            if (mutableSharedFlow.collect(zzgbeVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
