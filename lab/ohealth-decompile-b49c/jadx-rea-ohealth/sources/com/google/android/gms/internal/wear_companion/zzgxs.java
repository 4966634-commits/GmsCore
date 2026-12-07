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
final class zzgxs extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzgyw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgxs(zzgyw zzgywVar, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzgywVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzgxs(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzgxs) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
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
            zzgyw zzgywVar = this.zzb;
            zzbkz zzbkzVar = zzgywVar.zzf;
            String strZza = zzahh.zzb.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            nkm nkmVarZza = zzbkzVar.zza(strZza, zzgywVar);
            this.zza = 1;
            objZzb = zzbiy.zzb(nkmVarZza, this);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m4794boximpl(objZzb);
    }
}
