package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzbwo extends ContinuationImpl {
    int zza;
    int zzb;
    long zzc;
    double zzd;
    Object zze;
    /* synthetic */ Object zzf;
    final /* synthetic */ zzbwq zzg;
    int zzh;
    String zzi;
    Ref.ObjectRef zzj;
    Ref.ObjectRef zzk;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbwo(zzbwq zzbwqVar, Continuation continuation) {
        super(continuation);
        this.zzg = zzbwqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzf = obj;
        this.zzh |= Integer.MIN_VALUE;
        Object objZzj = this.zzg.zzj(this);
        return objZzj == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzj : Result.m4794boximpl(objZzj);
    }
}
