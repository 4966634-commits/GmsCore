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
final class zzigk extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ zzhyr zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzigk(zziic zziicVar, int i, zzhyr zzhyrVar, Continuation continuation) {
        super(1, continuation);
        this.zzb = zziicVar;
        this.zzc = i;
        this.zzd = zzhyrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzigk(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzigk) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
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
        zzigj zzigjVar = new zzigj(zziicVar, this.zzc, this.zzd, null);
        this.zza = 1;
        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, zzigjVar, this);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }
}
