package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzbmd extends ContinuationImpl {
    Object zza;
    boolean zzb;
    /* synthetic */ Object zzc;
    int zzd;

    public zzbmd(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zzd |= Integer.MIN_VALUE;
        Object objZza = zzbmg.zza(null, false, this);
        return objZza == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZza : Result.m4794boximpl(objZza);
    }
}
