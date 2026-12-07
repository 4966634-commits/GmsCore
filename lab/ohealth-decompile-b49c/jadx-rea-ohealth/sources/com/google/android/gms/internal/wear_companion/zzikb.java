package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzikb extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    int zze;
    int zzf;
    /* synthetic */ Object zzg;
    final /* synthetic */ zzikf zzh;
    int zzi;
    String zzj;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzikb(zzikf zzikfVar, Continuation continuation) {
        super(continuation);
        this.zzh = zzikfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzg = obj;
        this.zzi |= Integer.MIN_VALUE;
        return this.zzh.zzj(null, null, this);
    }
}
