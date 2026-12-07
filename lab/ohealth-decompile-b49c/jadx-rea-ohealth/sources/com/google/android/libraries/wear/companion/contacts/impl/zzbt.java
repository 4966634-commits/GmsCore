package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzcxb;
import com.google.android.gms.internal.wear_companion.zziys;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzbt extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzck zzb;
    int zzc;
    zziys zzd;
    zzcxb zze;
    String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbt(zzck zzckVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzckVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzE(null, null, this);
    }
}
