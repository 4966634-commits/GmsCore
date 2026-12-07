package com.google.android.libraries.wear.companion.deviceusagemetrics.listener;

import com.google.android.gms.wearable.DataItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ DeviceUsageMetricsSyncWorker zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ DataItem zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzj(DeviceUsageMetricsSyncWorker deviceUsageMetricsSyncWorker, String str, DataItem dataItem, Continuation continuation) {
        super(2, continuation);
        this.zzb = deviceUsageMetricsSyncWorker;
        this.zzc = str;
        this.zzd = dataItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzj(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            DeviceUsageMetricsSyncWorker deviceUsageMetricsSyncWorker = this.zzb;
            String str = this.zzc;
            DataItem dataItem = this.zzd;
            this.zza = 1;
            if (deviceUsageMetricsSyncWorker.zzl(str, dataItem, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
