package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzgbq extends ContinuationImpl {
    Object zza;
    Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzgch zzd;
    int zze;
    zzgag zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgbq(zzgch zzgchVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzgchVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzx(null, this);
    }
}
