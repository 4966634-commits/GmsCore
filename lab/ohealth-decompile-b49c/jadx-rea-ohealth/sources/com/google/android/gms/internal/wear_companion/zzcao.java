package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcao extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzcas zzc;
    int zzd;
    String zze;
    zzbpe zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcao(zzcas zzcasVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzcasVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzk(null, this);
    }
}
