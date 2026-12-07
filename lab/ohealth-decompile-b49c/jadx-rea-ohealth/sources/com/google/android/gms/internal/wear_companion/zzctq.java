package com.google.android.gms.internal.wear_companion;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes3.dex */
final class zzctq extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcts zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzctq(zzcts zzctsVar, String str, int i, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzctsVar;
        this.zzc = str;
        this.zzd = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzctq(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzctq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcts zzctsVar = this.zzb;
            SharedFlow sharedFlowZzb = zzctsVar.zzh.zzb();
            zzctp zzctpVar = new zzctp(zzctsVar, this.zzc, this.zzd);
            this.zza = 1;
            if (sharedFlowZzb.collect(zzctpVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
