package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzewm extends ContinuationImpl {
    boolean zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzewo zzc;
    int zzd;
    zzfbd zze;
    String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzewm(zzewo zzewoVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzewoVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzg(null, false, this);
    }
}
