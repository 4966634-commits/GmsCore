package com.google.android.libraries.wear.companion.deviceusagemetrics.listener;

import android.util.Log;
import androidx.work.ListenableWorker;
import com.google.android.gms.internal.wear_companion.zzapr;
import com.google.android.gms.internal.wear_companion.zzaqc;
import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.android.gms.internal.wear_companion.zzbir;
import com.google.android.gms.internal.wear_companion.zzdbi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.deviceusagemetrics.common.DeviceUsageMetricsType;
import java.util.Iterator;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzn extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    final /* synthetic */ DeviceUsageMetricsSyncWorker zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(DeviceUsageMetricsSyncWorker deviceUsageMetricsSyncWorker, Continuation continuation) {
        super(2, continuation);
        this.zze = deviceUsageMetricsSyncWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzn(this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r13 != r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b0, code lost:
    
        if (r13 != r0) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0174  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00b0 -> B:33:0x00b2). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzbib zzbibVar;
        zzn zznVar;
        Iterator it;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzd;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceUsageMetricsSyncWorker deviceUsageMetricsSyncWorker = this.zze;
            this.zzd = 1;
            obj = deviceUsageMetricsSyncWorker.zzh(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                zznVar = this;
                Set set = (Set) obj;
                if (set.isEmpty()) {
                    return ListenableWorker.Result.failure();
                }
                it = set.iterator();
                if (it.hasNext()) {
                }
                str = DeviceUsageMetricsSyncWorker.zzk;
                if (Log.isLoggable(str, 4)) {
                }
                return ListenableWorker.Result.success();
            }
            zzbir zzkVar = (zzbir) this.zzc;
            String str2 = (String) this.zzb;
            it = (Iterator) this.zza;
            ResultKt.throwOnFailure(obj);
            zznVar = this;
            int i2 = zzm.zza[((SuccessOrFailure) obj).ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                String str3 = DeviceUsageMetricsSyncWorker.zzk;
                if (Log.isLoggable(str3, 4)) {
                    DeviceUsageMetricsType deviceUsageMetricsType = DeviceUsageMetricsType.ON_OFF_BODY;
                    StringBuilder sb = new StringBuilder(String.valueOf(deviceUsageMetricsType).length() + 56 + String.valueOf(str2).length());
                    sb.append("Response received for ");
                    sb.append(deviceUsageMetricsType);
                    sb.append(" - Failed to update data item for ");
                    sb.append(str2);
                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str3, it2.next());
                    }
                }
                zznVar.zze.zzk(str2, zzkVar);
                str = DeviceUsageMetricsSyncWorker.zzk;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it3 = StringsKt.chunked("Finished device usage metrics full sync task.", 4064 - str.length()).iterator();
                    while (it3.hasNext()) {
                        Log.i(str, it3.next());
                    }
                }
                return ListenableWorker.Result.success();
            }
            String str4 = DeviceUsageMetricsSyncWorker.zzk;
            if (Log.isLoggable(str4, 4)) {
                DeviceUsageMetricsType deviceUsageMetricsType2 = DeviceUsageMetricsType.ON_OFF_BODY;
                StringBuilder sb2 = new StringBuilder(String.valueOf(deviceUsageMetricsType2).length() + 91);
                sb2.append("Response received for ");
                sb2.append(deviceUsageMetricsType2);
                sb2.append(" - data item update operation successful. Waiting for data item sync.");
                Iterator<String> it4 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
                while (it4.hasNext()) {
                    Log.i(str4, it4.next());
                }
            }
            if (it.hasNext()) {
                str2 = (String) it.next();
                DeviceUsageMetricsSyncWorker deviceUsageMetricsSyncWorker2 = zznVar.zze;
                zzg zzgVar = DeviceUsageMetricsSyncWorker.zza;
                zzkVar = new zzk(deviceUsageMetricsSyncWorker2, str2);
                deviceUsageMetricsSyncWorker2.zzj(str2, zzkVar);
                zzdbi zzdbiVar = deviceUsageMetricsSyncWorker2.zzd;
                if (zzdbiVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceUsageMetricsSyncRequestSender");
                    zzdbiVar = null;
                }
                zzapr zzaprVar = zzapr.TYPE_ON_OFF_BODY;
                zznVar.zza = it;
                zznVar.zzb = str2;
                zznVar.zzc = zzkVar;
                zznVar.zzd = 3;
                obj = zzdbiVar.zza(str2, zzaprVar, zznVar);
            }
            str = DeviceUsageMetricsSyncWorker.zzk;
            if (Log.isLoggable(str, 4)) {
            }
            return ListenableWorker.Result.success();
        }
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            return ListenableWorker.Result.retry();
        }
        zzbib zzbibVar2 = this.zze.zzj;
        if (zzbibVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("capabilityManager");
            zzbibVar = null;
        } else {
            zzbibVar = zzbibVar2;
        }
        this.zzd = 2;
        zzg zzgVar2 = DeviceUsageMetricsSyncWorker.zza;
        String strZza = zzaqc.zzg.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
        zznVar = this;
        obj = zzbibVar.zzc(strZza, false, zznVar);
    }
}
