package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzgyg extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzgyw zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgyg(zzgyw zzgywVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzgywVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzA = this.zzb.zzA(this);
        return objZzA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzA : Result.m4794boximpl(objZzA);
    }
}
