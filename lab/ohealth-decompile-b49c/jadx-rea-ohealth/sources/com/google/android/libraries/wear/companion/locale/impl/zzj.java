package com.google.android.libraries.wear.companion.locale.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzj extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzk zzb;
    int zzc;
    String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzj(zzk zzkVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzkVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zza(this);
    }
}
