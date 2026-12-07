package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzctm extends ContinuationImpl {
    Object zza;
    int zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzcts zzd;
    int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzctm(zzcts zzctsVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzctsVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IllegalStateException {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        Object objZzi = this.zzd.zzi(null, 0, this);
        return objZzi == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzi : Result.m4794boximpl(objZzi);
    }
}
