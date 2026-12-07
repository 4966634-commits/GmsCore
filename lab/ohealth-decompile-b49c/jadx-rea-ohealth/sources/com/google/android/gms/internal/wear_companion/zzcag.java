package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcag extends ContinuationImpl {
    Object zza;
    boolean zzb;
    boolean zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzcas zze;
    int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcag(zzcas zzcasVar, Continuation continuation) {
        super(continuation);
        this.zze = zzcasVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzK(null, null, false, false, this);
    }
}
