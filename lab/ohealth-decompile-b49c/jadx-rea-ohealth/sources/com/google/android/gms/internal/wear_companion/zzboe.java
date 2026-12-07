package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzboe extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzbok zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzboe(zzbok zzbokVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzbokVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzn = this.zzb.zzn(this);
        return objZzn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzn : Result.m4794boximpl(objZzn);
    }
}
