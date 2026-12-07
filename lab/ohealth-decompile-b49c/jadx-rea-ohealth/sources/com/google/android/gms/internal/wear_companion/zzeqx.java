package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzeqx extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzerj zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeqx(zzerj zzerjVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzerjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzu = this.zzb.zzu(null, this);
        return objZzu == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzu : Result.m4794boximpl(objZzu);
    }
}
