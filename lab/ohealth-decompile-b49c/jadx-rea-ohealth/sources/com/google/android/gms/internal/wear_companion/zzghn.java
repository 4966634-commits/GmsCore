package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzghn extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzghr zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzghn(zzghr zzghrVar, String str, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzghrVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzghn(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzghn) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzb = ((Result) obj).getZza();
        } else {
            zzghr zzghrVar = this.zzb;
            nkm<Void> nkmVarEnableConnection = zzghrVar.zzc.enableConnection(this.zzc);
            Intrinsics.checkNotNullExpressionValue(nkmVarEnableConnection, "enableConnection(...)");
            this.zza = 1;
            objZzb = zzbiy.zzb(nkmVarEnableConnection, this);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m4794boximpl(objZzb);
    }
}
