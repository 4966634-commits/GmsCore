package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcvj extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzcvo zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcvj(zzcvo zzcvoVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzcvoVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZze = this.zzb.zze(null, null, false, this);
        return objZze == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZze : Result.m4794boximpl(objZze);
    }
}
