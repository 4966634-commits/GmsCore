package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzgwx extends ContinuationImpl {
    int zza;
    int zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzgwz zze;
    int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgwx(zzgwz zzgwzVar, Continuation continuation) {
        super(continuation);
        this.zze = zzgwzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzh(this);
    }
}
