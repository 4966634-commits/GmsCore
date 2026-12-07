package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzbie extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzbih zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbie(zzbih zzbihVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzbihVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZza = this.zzb.zza(null, this);
        return objZza == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZza : Result.m4794boximpl(objZza);
    }
}
