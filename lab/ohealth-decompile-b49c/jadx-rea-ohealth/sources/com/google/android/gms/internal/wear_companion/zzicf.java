package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzicf extends ContinuationImpl {
    Object zza;
    int zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzicq zzd;
    int zze;
    zzicq zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzicf(zzicq zzicqVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzicqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzf(null, this);
    }
}
