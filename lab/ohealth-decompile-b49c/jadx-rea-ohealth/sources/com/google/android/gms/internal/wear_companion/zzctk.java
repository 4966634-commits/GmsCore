package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzctk extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    Object zzf;
    int zzg;
    /* synthetic */ Object zzh;
    final /* synthetic */ zzcts zzi;
    int zzj;
    zzctl zzk;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzctk(zzcts zzctsVar, Continuation continuation) {
        super(continuation);
        this.zzi = zzctsVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzh = obj;
        this.zzj |= Integer.MIN_VALUE;
        return this.zzi.zzh(null, 0, this);
    }
}
