package com.google.android.libraries.wear.companion.contacts.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzcd extends ContinuationImpl {
    boolean zza;
    long zzb;
    Object zzc;
    Object zzd;
    int zze;
    /* synthetic */ Object zzf;
    final /* synthetic */ zzck zzg;
    int zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcd(zzck zzckVar, Continuation continuation) {
        super(continuation);
        this.zzg = zzckVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzf = obj;
        this.zzh |= Integer.MIN_VALUE;
        return this.zzg.zzD(false, this);
    }
}
