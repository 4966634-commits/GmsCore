package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes3.dex */
final class zzeqz extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzerj zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeqz(zzerj zzerjVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzerjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzeqz(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeqz) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            Deferred deferredZze = this.zzb.zze();
            if (deferredZze == null) {
                return null;
            }
            this.zza = 1;
            obj = deferredZze.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return (Result) obj;
    }
}
