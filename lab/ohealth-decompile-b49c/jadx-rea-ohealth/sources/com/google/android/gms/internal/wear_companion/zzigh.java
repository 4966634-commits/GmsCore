package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzigh extends ContinuationImpl {
    Object zza;
    int zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zziic zzd;
    int zze;
    zzhyr zzf;
    zzifg zzg;
    zzciu zzh;
    zzifj zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzigh(zziic zziicVar, Continuation continuation) {
        super(continuation);
        this.zzd = zziicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzav(null, this);
    }
}
