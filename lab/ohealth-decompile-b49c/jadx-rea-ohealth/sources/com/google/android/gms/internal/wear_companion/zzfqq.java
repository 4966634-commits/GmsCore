package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzfqq extends ContinuationImpl {
    Object zza;
    boolean zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzfrd zzd;
    int zze;
    zzfrd zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfqq(zzfrd zzfrdVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzfrdVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        Object objZzl = zzfrd.zzl(this.zzd, false, this);
        return objZzl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzl : Result.m4794boximpl(objZzl);
    }
}
