package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzbyj extends ContinuationImpl {
    Object zza;
    Object zzb;
    long zzc;
    /* synthetic */ Object zzd;
    int zze;
    zzbgz zzf;

    public zzbyj(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zze |= Integer.MIN_VALUE;
        return zzbyo.zzb(null, null, null, 0L, null, this);
    }
}
