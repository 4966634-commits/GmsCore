package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcty extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzctz zzb;
    int zzc;
    zzbyb zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcty(zzctz zzctzVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzctzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzc(null, this);
    }
}
