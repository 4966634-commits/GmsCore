package com.google.android.libraries.wear.protogen.manager.local;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzd extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ a zze;
    int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(a aVar, Continuation continuation) {
        super(continuation);
        this.zze = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return a.b(this.zze, null, null, this);
    }
}
