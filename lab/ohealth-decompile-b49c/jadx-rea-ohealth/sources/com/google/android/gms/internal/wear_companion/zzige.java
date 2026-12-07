package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzige extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    Object zzf;
    Object zzg;
    Object zzh;
    Object zzi;
    Object zzj;
    Object zzk;
    /* synthetic */ Object zzl;
    final /* synthetic */ zziic zzm;
    int zzn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzige(zziic zziicVar, Continuation continuation) {
        super(continuation);
        this.zzm = zziicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzl = obj;
        this.zzn |= Integer.MIN_VALUE;
        return this.zzm.zzaB(this);
    }
}
