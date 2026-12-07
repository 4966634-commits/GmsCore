package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzgiy extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzgja zzb;
    int zzc;
    zzgja zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgiy(zzgja zzgjaVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzgjaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return zzgja.zzd(this.zzb, this);
    }
}
