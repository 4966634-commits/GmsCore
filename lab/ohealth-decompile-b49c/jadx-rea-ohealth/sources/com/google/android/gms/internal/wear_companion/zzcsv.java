package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcsv extends ContinuationImpl {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzcsw zzc;
    int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcsv(zzcsw zzcswVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzcswVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzy(this);
    }
}
