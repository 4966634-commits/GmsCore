package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzftj extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    Object zzf;
    /* synthetic */ Object zzg;
    final /* synthetic */ zzftm zzh;
    int zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzftj(zzftm zzftmVar, Continuation continuation) {
        super(continuation);
        this.zzh = zzftmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzg = obj;
        this.zzi |= Integer.MIN_VALUE;
        return this.zzh.zzd(this);
    }
}
