package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzghk extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzghr zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzghk(zzghr zzghrVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzghrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzj = this.zzb.zzj(null, this);
        return objZzj == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzj : Result.m4794boximpl(objZzj);
    }
}
