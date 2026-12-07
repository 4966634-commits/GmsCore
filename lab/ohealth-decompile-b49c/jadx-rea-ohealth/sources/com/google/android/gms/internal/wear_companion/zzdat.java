package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdat extends ContinuationImpl {
    long zza;
    long zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzdbb zze;
    int zzf;
    Long zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdat(zzdbb zzdbbVar, Continuation continuation) {
        super(continuation);
        this.zze = zzdbbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzP(0L, 0L, null, this);
    }
}
