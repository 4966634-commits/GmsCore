package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzggp extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzggv zzb;
    int zzc;
    zzakd zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzggp(zzggv zzggvVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzggvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzO(null, this);
    }
}
