package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzidd extends ContinuationImpl {
    int zza;
    int zzb;
    int zzc;
    Object zzd;
    /* synthetic */ Object zze;
    final /* synthetic */ zzidf zzf;
    int zzg;
    String zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzidd(zzidf zzidfVar, Continuation continuation) {
        super(continuation);
        this.zzf = zzidfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zze = obj;
        this.zzg |= Integer.MIN_VALUE;
        return this.zzf.zza(0, 0, null, 0, null, this);
    }
}
