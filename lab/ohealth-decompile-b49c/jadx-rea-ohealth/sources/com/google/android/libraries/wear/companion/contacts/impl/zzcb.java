package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzjoj;
import com.google.android.gms.internal.wear_companion.zzjom;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzcb extends ContinuationImpl {
    Object zza;
    long zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzck zzd;
    int zze;
    zzjom zzf;
    zzjoj zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcb(zzck zzckVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzckVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zze(0L, this);
    }
}
