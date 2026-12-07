package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzihj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ zzaqh zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzihj(zziic zziicVar, zzaqh zzaqhVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziicVar;
        this.zzc = zzaqhVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzihj(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzihj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zziic zziicVar = this.zzb;
            zzaqh zzaqhVar = this.zzc;
            this.zza = 1;
            if (zziicVar.zzaE(zzaqhVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zziic zziicVar2 = this.zzb;
        zziicVar2.zzam();
        zziicVar2.zzaq();
        zziicVar2.zzar();
        return Unit.INSTANCE;
    }
}
