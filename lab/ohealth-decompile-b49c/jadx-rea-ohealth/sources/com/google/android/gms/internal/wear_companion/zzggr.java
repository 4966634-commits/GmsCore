package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzggr extends ContinuationImpl {
    int zza;
    int zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzggv zze;
    int zzf;
    zzajw zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzggr(zzggv zzggvVar, Continuation continuation) {
        super(continuation);
        this.zze = zzggvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzl(this);
    }
}
