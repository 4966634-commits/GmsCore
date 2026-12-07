package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzfqh extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzfrd zzb;
    int zzc;
    zzfrd zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfqh(zzfrd zzfrdVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzfrdVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzz = this.zzb.zzz(this);
        return objZzz == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzz : Result.m4794boximpl(objZzz);
    }
}
