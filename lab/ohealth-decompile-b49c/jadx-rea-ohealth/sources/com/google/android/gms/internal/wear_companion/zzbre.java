package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzbre extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzbrh zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbre(zzbrh zzbrhVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzbrhVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzk = this.zzb.zzk(this);
        return objZzk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzk : Result.m4794boximpl(objZzk);
    }
}
