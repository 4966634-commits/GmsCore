package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzgyv extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzgyw zzb;
    int zzc;
    zzbyb zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgyv(zzgyw zzgywVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzgywVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzz(this);
    }
}
