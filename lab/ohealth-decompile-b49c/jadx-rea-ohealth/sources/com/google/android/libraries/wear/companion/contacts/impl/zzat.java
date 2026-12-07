package com.google.android.libraries.wear.companion.contacts.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzat extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ ContactsSyncPeriodicWorker zzc;
    int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzat(ContactsSyncPeriodicWorker contactsSyncPeriodicWorker, Continuation continuation) {
        super(continuation);
        this.zzc = contactsSyncPeriodicWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzf(null, this);
    }
}
