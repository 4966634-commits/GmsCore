package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcvi extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzcvo zzb;
    int zzc;
    String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcvi(zzcvo zzcvoVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzcvoVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzi = this.zzb.zzi(null, this);
        return objZzi == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzi : Result.m4794boximpl(objZzi);
    }
}
