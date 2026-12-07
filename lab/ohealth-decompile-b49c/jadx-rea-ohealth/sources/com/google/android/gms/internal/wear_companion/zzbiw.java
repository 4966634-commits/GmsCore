package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzbiw extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    int zzc;

    public zzbiw(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzi = zzbiy.zzi(null, this);
        return objZzi == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzi : Result.m4794boximpl(objZzi);
    }
}
