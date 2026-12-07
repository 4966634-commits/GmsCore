package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcby extends ContinuationImpl {
    Object zza;
    Object zzb;
    int zzc;
    int zzd;
    /* synthetic */ Object zze;
    final /* synthetic */ zzcbz zzf;
    int zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcby(zzcbz zzcbzVar, Continuation continuation) {
        super(continuation);
        this.zzf = zzcbzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zze = obj;
        this.zzg |= Integer.MIN_VALUE;
        return this.zzf.zza(null, this);
    }
}
