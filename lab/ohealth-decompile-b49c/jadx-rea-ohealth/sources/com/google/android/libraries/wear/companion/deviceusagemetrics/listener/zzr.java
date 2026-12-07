package com.google.android.libraries.wear.companion.deviceusagemetrics.listener;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzr extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ DeviceUsageMetricsSyncWorker zzc;
    int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(DeviceUsageMetricsSyncWorker deviceUsageMetricsSyncWorker, Continuation continuation) {
        super(continuation);
        this.zzc = deviceUsageMetricsSyncWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzi(null, this);
    }
}
