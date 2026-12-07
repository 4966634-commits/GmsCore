package com.google.android.libraries.wear.companion.watch.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
public final class zzbx extends ContinuationImpl {
    /* synthetic */ Object zza;
    int zzb;
    final /* synthetic */ zzby zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbx(zzby zzbyVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzbyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzb |= Integer.MIN_VALUE;
        return this.zzc.emit(null, this);
    }
}
