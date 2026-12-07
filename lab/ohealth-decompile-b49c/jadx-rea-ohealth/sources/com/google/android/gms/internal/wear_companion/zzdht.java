package com.google.android.gms.internal.wear_companion;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes3.dex */
final class zzdht extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdic zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdht(zzdic zzdicVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdht(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdht) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdic zzdicVar = this.zzb;
            MutableSharedFlow mutableSharedFlowZza = zzdicVar.zzd.zza();
            zzdhs zzdhsVar = new zzdhs(zzdicVar);
            this.zza = 1;
            if (mutableSharedFlowZza.collect(zzdhsVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
