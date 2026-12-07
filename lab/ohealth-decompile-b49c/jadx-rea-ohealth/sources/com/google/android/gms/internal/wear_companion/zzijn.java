package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzijn extends ContinuationImpl {
    int zza;
    Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zziju zzd;
    int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzijn(zziju zzijuVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzijuVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzc(null, this);
    }
}
