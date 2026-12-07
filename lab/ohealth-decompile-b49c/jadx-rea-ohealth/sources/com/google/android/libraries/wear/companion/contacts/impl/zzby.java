package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzil;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzby extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzck zzb;
    int zzc;
    zzil zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzby(zzck zzckVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzckVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzJ(this);
    }
}
