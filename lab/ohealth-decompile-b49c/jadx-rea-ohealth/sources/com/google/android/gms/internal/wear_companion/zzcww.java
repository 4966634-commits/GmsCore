package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcww extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    int zzc;

    public zzcww(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzc |= Integer.MIN_VALUE;
        return zzcwx.zza(null, this);
    }
}
