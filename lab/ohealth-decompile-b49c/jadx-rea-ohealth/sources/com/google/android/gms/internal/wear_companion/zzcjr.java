package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes3.dex */
final class zzcjr extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ Function1 zzc;
    final /* synthetic */ zzcjt zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcjr(Function1 function1, zzcjt zzcjtVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = function1;
        this.zzd = zzcjtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcjr(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcjr) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            function1 = (Function1) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Function1 function12 = this.zzc;
            Deferred deferredZza = this.zzd.zza();
            this.zza = function12;
            this.zzb = 1;
            Object objAwait = deferredZza.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objAwait;
            function1 = function12;
        }
        function1.invoke(obj);
        return Unit.INSTANCE;
    }
}
