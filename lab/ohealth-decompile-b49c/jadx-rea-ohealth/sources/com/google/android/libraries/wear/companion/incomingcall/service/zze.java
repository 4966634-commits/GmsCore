package com.google.android.libraries.wear.companion.incomingcall.service;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zze extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzf zzb;
    int zzc;
    String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zze(zzf zzfVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzb(null, null, this);
    }
}
