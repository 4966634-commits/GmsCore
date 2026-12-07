package com.google.android.libraries.wear.companion.contacts.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzao extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ ContactsSyncOneTimeWorker zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzao(ContactsSyncOneTimeWorker contactsSyncOneTimeWorker, Continuation continuation) {
        super(continuation);
        this.zzb = contactsSyncOneTimeWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.doWork(this);
    }
}
