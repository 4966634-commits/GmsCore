package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzike extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    /* synthetic */ Object zze;
    final /* synthetic */ zzikf zzf;
    int zzg;
    String zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzike(zzikf zzikfVar, Continuation continuation) {
        super(continuation);
        this.zzf = zzikfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zze = obj;
        this.zzg |= Integer.MIN_VALUE;
        return this.zzf.zzi(null, this);
    }
}
