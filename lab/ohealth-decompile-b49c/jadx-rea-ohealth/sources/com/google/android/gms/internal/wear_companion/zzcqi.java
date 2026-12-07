package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcqi extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzcqj zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcqi(zzcqj zzcqjVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzcqjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzd = this.zzb.zzd(null, this);
        return objZzd == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzd : Result.m4794boximpl(objZzd);
    }
}
