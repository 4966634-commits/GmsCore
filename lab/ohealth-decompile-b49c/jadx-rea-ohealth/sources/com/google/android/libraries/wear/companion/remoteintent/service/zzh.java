package com.google.android.libraries.wear.companion.remoteintent.service;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzh extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    /* synthetic */ Object zzf;
    final /* synthetic */ OpenRemoteIntentService zzg;
    int zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzh(OpenRemoteIntentService openRemoteIntentService, Continuation continuation) {
        super(continuation);
        this.zzg = openRemoteIntentService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzf = obj;
        this.zzh |= Integer.MIN_VALUE;
        return this.zzg.zzf(null, null, null, this);
    }
}
