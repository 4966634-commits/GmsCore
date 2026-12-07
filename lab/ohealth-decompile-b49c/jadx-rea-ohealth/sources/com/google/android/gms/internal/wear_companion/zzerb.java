package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzerb extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzerj zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzerb(zzerj zzerjVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzerjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzt = this.zzb.zzt(null, this);
        return objZzt == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzt : Result.m4794boximpl(objZzt);
    }
}
