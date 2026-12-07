package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes3.dex */
final class zzboi extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Deferred zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzboi(Deferred deferred, Continuation continuation) {
        super(2, continuation);
        this.zzb = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzboi(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzboi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            if (this.zza != 0) {
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred deferred = this.zzb;
                this.zza = 1;
                obj = deferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = ((Result) obj).getZza();
        } catch (CancellationException e) {
            objCreateFailure = Result.INSTANCE.createFailure(e);
        }
        return Result.m4794boximpl(objCreateFailure);
    }
}
