package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzecr extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    /* synthetic */ Object zzf;
    final /* synthetic */ zzecs zzg;
    int zzh;
    zzebz zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzecr(zzecs zzecsVar, Continuation continuation) {
        super(continuation);
        this.zzg = zzecsVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzf = obj;
        this.zzh |= Integer.MIN_VALUE;
        return this.zzg.emit(null, this);
    }
}
