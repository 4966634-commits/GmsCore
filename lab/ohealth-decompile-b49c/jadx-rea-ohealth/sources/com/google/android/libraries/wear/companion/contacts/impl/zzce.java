package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzcxb;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzce extends ContinuationImpl {
    Object zza;
    Object zzb;
    long zzc;
    boolean zzd;
    int zze;
    /* synthetic */ Object zzf;
    final /* synthetic */ zzck zzg;
    int zzh;
    zzcxb zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzce(zzck zzckVar, Continuation continuation) {
        super(continuation);
        this.zzg = zzckVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzf = obj;
        this.zzh |= Integer.MIN_VALUE;
        return this.zzg.zzP(null, 0L, null, null, this);
    }
}
