package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzihu extends ContinuationImpl {
    int zza;
    int zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zziic zze;
    int zzf;
    zziif zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzihu(zziic zziicVar, Continuation continuation) {
        super(continuation);
        this.zze = zziicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzaL(0, null, this);
    }
}
