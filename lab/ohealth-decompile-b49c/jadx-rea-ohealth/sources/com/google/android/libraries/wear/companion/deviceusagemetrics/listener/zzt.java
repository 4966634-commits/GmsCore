package com.google.android.libraries.wear.companion.deviceusagemetrics.listener;

import com.google.android.gms.internal.wear_companion.zzapd;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzt extends ContinuationImpl {
    Object zza;
    Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ DeviceUsageMetricsSyncWorker zzd;
    int zze;
    String zzf;
    zzapd zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzt(DeviceUsageMetricsSyncWorker deviceUsageMetricsSyncWorker, Continuation continuation) {
        super(continuation);
        this.zzd = deviceUsageMetricsSyncWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzl(null, null, this);
    }
}
