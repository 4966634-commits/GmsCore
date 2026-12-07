package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzcfv extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzcfy zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcfv(zzcfy zzcfyVar, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzcfyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzcfv(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzcfv) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZza = ((Result) obj).getZza();
        } else {
            zzbib zzbibVar = this.zzb.zza;
            String strZza = zzfs.zzk.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            this.zza = 1;
            objZza = zzbibVar.zza(strZza, this);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m4794boximpl(objZza);
    }
}
