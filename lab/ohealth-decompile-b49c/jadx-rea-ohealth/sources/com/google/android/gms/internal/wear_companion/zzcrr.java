package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcrr extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzcrs zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcrr(zzcrs zzcrsVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzcrsVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return zzcrs.zzb(this.zzb, this);
    }
}
