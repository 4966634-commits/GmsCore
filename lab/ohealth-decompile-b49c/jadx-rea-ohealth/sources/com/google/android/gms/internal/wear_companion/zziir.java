package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zziir extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    /* synthetic */ Object zze;
    final /* synthetic */ zziit zzf;
    int zzg;
    String zzh;
    String zzi;
    zzaum zzj;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziir(zziit zziitVar, Continuation continuation) {
        super(continuation);
        this.zzf = zziitVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zze = obj;
        this.zzg |= Integer.MIN_VALUE;
        Object objZzp = this.zzf.zzp(null, null, null, 0, this);
        return objZzp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzp : Result.m4794boximpl(objZzp);
    }
}
