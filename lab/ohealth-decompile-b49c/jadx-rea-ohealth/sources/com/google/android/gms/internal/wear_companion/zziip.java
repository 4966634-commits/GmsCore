package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zziip extends ContinuationImpl {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zziit zzc;
    int zzd;
    String zze;
    Integer zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziip(zziit zziitVar, Continuation continuation) {
        super(continuation);
        this.zzc = zziitVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzv(0, null, null, this);
    }
}
