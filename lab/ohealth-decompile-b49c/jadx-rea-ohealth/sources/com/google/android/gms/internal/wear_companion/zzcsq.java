package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcsq extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzcsw zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcsq(zzcsw zzcswVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzcswVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzx = this.zzb.zzx(null, null, this);
        return objZzx == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzx : Result.m4794boximpl(objZzx);
    }
}
