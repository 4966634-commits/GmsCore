package com.google.android.libraries.wear.companion.contacts.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzad extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzak zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzad(zzak zzakVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzakVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzi(null, this);
    }
}
