package com.google.android.libraries.wear.companion.deviceusagemetrics.listener;

import android.util.Log;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.PeriodicWorkRequest;
import com.google.android.gms.internal.wear_companion.zzdbh;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zze extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzf zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zze(zzf zzfVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zze(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zze) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdbh zzdbhVar = this.zzb.zze;
            this.zza = 1;
            if (zzdbhVar.zzb(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = zzf.zzi;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering periodic device usage metrics sync.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzf zzfVar = this.zzb;
        PeriodicWorkRequest.Builder builder = new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) DeviceUsageMetricsSyncWorker.class, zzfVar.zzd.getPeriodicSyncIntervalDays(), TimeUnit.DAYS);
        if (zzfVar.zzd.getRequirePeriodicSyncPhoneOnCharging()) {
            builder.setConstraints(new Constraints.Builder().setRequiresCharging(true).build());
        }
        builder.setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 30L, TimeUnit.MINUTES);
        zzfVar.zzb.enqueueUniquePeriodicWork("DeviceMetricsWorker", ExistingPeriodicWorkPolicy.KEEP, builder.build());
        return Unit.INSTANCE;
    }
}
