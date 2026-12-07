package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzccj extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzccl zze;
    int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzccj(zzccl zzcclVar, Continuation continuation) {
        super(continuation);
        this.zze = zzcclVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zza(null, null, null, this);
    }
}
