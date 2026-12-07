package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.libraries.wear.companion.watch.UnpairResult;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzv extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzw zzb;
    int zzc;
    String zzd;
    UnpairResult zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzv(zzw zzwVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzwVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzc(null, null, this);
    }
}
