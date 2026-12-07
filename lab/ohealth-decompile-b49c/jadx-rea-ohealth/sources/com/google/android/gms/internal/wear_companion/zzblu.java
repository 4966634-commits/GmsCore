package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzblu extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzblv zzb;
    int zzc;
    zzblv zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzblu(zzblv zzblvVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzblvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzb = zzblv.zzb(this.zzb, this);
        return objZzb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzb : Result.m4794boximpl(objZzb);
    }
}
