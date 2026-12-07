package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zziny extends ContinuationImpl {
    Object zza;
    Object zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zziob zze;
    int zzf;
    String zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziny(zziob zziobVar, Continuation continuation) {
        super(continuation);
        this.zze = zziobVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzc(null, null, this);
    }
}
