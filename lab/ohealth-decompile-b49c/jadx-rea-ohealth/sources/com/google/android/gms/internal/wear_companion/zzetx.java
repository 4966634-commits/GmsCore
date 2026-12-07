package com.google.android.gms.internal.wear_companion;

import java.time.LocalDateTime;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
final class zzetx extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzetz zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzetx(zzetz zzetzVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzetzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzetx(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzetx) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzetz zzetzVar = this.zzb;
            zzetzVar.zzm = LocalDateTime.now();
            StateFlow stateFlowZze = zzetzVar.zze();
            zzetw zzetwVar = new zzetw(zzetzVar);
            this.zza = 1;
            if (stateFlowZze.collect(zzetwVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
