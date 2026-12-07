package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzjoj;
import com.google.android.gms.internal.wear_companion.zzjom;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzci extends ContinuationImpl {
    Object zza;
    Object zzb;
    boolean zzc;
    int zzd;
    long zze;
    /* synthetic */ Object zzf;
    final /* synthetic */ zzck zzg;
    int zzh;
    String zzi;
    zzjom zzj;
    zzjoj zzk;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzci(zzck zzckVar, Continuation continuation) {
        super(continuation);
        this.zzg = zzckVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzf = obj;
        this.zzh |= Integer.MIN_VALUE;
        return this.zzg.zzf(null, null, this);
    }
}
