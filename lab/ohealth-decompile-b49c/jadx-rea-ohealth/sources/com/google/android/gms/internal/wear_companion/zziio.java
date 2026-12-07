package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zziio extends ContinuationImpl {
    int zza;
    int zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zziit zze;
    int zzf;
    String zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziio(zziit zziitVar, Continuation continuation) {
        super(continuation);
        this.zze = zziitVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzu(0, null, 0, null, this);
    }
}
