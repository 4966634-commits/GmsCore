package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzgne extends ContinuationImpl {
    int zza;
    long zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzgnl zzd;
    int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgne(zzgnl zzgnlVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzgnlVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzH(null, null, this);
    }
}
