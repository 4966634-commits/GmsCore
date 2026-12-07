package com.google.android.libraries.wear.companion.contacts.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
final class zzbw extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzck zzb;
    int zzc;
    Ref.LongRef zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbw(zzck zzckVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzckVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzO(0L, null, this);
    }
}
