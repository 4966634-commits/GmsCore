package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zziik extends ContinuationImpl {
    Object zza;
    Object zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zziit zze;
    int zzf;
    String zzg;
    String zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziik(zziit zziitVar, Continuation continuation) {
        super(continuation);
        this.zze = zziitVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        Object objZzn = this.zze.zzn(null, 0, null, this);
        return objZzn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzn : Result.m4794boximpl(objZzn);
    }
}
