package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzioo extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zziot zzb;
    int zzc;
    zzr zzd;
    zzbjb zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzioo(zziot zziotVar, Continuation continuation) {
        super(continuation);
        this.zzb = zziotVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzm(null, this);
    }
}
