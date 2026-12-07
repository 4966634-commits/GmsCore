package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzczh extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzczj zzb;
    int zzc;
    String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzczh(zzczj zzczjVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzczjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzb = this.zzb.zzb(null, this);
        return objZzb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzb : Result.m4794boximpl(objZzb);
    }
}
