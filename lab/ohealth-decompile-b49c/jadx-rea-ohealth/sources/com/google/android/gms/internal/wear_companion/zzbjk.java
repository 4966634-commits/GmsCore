package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzbjk extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    int zzc;

    public zzbjk(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzc |= Integer.MIN_VALUE;
        return zzbjl.zza(null, null, this);
    }
}
