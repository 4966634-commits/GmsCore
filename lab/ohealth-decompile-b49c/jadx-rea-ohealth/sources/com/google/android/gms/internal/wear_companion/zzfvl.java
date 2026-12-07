package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzfvl extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzfvs zzb;
    int zzc;
    byte[] zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfvl(zzfvs zzfvsVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzfvsVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzr(null, 0, 0, this);
    }
}
