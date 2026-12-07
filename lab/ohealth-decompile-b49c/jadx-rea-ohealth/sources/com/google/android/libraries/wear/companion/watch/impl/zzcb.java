package com.google.android.libraries.wear.companion.watch.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzcb extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzcp zzb;
    int zzc;
    zzcp zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcb(zzcp zzcpVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzcpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return zzcp.zzg(this.zzb, this);
    }
}
