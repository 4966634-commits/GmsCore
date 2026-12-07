package com.google.android.libraries.wear.companion.timesync.impl;

import com.google.android.gms.internal.wear_companion.zzcic;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzo extends ContinuationImpl {
    Object zza;
    Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzr zzd;
    int zze;
    zzcic zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzo(zzr zzrVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zze(null, this);
    }
}
