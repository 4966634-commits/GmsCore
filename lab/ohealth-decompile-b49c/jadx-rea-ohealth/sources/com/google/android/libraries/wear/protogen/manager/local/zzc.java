package com.google.android.libraries.wear.protogen.manager.local;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzc extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ a zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(a aVar, Continuation continuation) {
        super(continuation);
        this.zzb = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.c(null, null, this);
    }
}
