package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes4.dex */
final class zzbf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbr zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbf(zzbr zzbrVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbf(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            long j = zzbs.zza;
            this.zza = 1;
            if (DelayKt.m6353delayVtjQ1oo(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzbr zzbrVar = this.zzb;
        Result result = (Result) zzbrVar.zzR.zza();
        if (result == null || !Result.m4803isSuccessimpl(result.getZza())) {
            zzbrVar.refreshPairedWatches();
        }
        return Unit.INSTANCE;
    }
}
