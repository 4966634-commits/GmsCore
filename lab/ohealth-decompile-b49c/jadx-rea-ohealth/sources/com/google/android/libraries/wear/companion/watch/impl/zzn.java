package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzn extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzp zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzp zzpVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZza = this.zzb.zza(null, false, false, false, this);
        return objZza == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZza : Result.m4794boximpl(objZza);
    }
}
