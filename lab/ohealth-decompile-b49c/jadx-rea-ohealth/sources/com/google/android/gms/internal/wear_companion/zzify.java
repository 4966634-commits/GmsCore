package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzify extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zziic zzb;
    int zzc;
    zziic zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzify(zziic zziicVar, Continuation continuation) {
        super(continuation);
        this.zzb = zziicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return zziic.zzf(this.zzb, this);
    }
}
