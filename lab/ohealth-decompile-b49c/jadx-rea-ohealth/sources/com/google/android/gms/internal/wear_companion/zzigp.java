package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
final class zzigp extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ zzaqh zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzigp(zziic zziicVar, zzaqh zzaqhVar, Continuation continuation) {
        super(1, continuation);
        this.zzb = zziicVar;
        this.zzc = zzaqhVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzigp(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzigp) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zziic zziicVar = this.zzb;
        CoroutineDispatcher coroutineDispatcher = zziicVar.zzi;
        zzigo zzigoVar = new zzigo(zziicVar, this.zzc, null);
        this.zza = 1;
        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, zzigoVar, this);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }
}
