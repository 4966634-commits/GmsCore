package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzggn extends ContinuationImpl {
    long zza;
    long zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzggv zzd;
    int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzggn(zzggv zzggvVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzggvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzy(0L, this);
    }
}
