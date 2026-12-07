package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfqk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfrd zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfqk(zzfrd zzfrdVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfrdVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfqk(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfqk) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzl = ((Result) obj).getZza();
        } else {
            zzfrd zzfrdVar = this.zzb;
            this.zza = 1;
            objZzl = zzfrd.zzl(zzfrdVar, false, this);
            if (objZzl == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m4794boximpl(objZzl);
    }
}
