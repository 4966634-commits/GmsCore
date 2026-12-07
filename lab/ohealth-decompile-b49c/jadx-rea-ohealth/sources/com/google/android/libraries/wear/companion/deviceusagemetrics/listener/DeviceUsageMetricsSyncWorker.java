package com.google.android.libraries.wear.companion.deviceusagemetrics.listener;

import android.content.Context;
import android.util.Log;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.android.gms.internal.wear_companion.zzaox;
import com.google.android.gms.internal.wear_companion.zzapd;
import com.google.android.gms.internal.wear_companion.zzaqc;
import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.android.gms.internal.wear_companion.zzbir;
import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzdbh;
import com.google.android.gms.internal.wear_companion.zzdbi;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import com.google.android.libraries.wear.companion.battery.BatteryStatistics;
import com.google.android.libraries.wear.companion.battery.BatteryStatus;
import com.google.android.libraries.wear.companion.deviceusagemetrics.common.DeviceUsageMetricsType;
import com.google.android.libraries.wear.companion.init.configuration.DeviceUsageMetricsSyncConfiguration;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0002_`B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0011\u0010\nJ\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ \u0010\"\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b\"\u0010#R(\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b+\u0010,\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u0010-\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b-\u0010&\u0012\u0004\b0\u0010,\u001a\u0004\b.\u0010(\"\u0004\b/\u0010*R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bL\u0010M\u0012\u0004\bR\u0010,\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^¨\u0006a"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/listener/DeviceUsageMetricsSyncWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$Result;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "nodeId", "Lcom/google/android/libraries/wear/common/communication/wearable/common/SingleDataEventListener;", "createOnOffBodyListener", "(Ljava/lang/String;)Lcom/google/android/libraries/wear/common/communication/wearable/common/SingleDataEventListener;", "", "shouldReschedulePeriodicSync", "Lcom/google/android/libraries/wear/companion/watch/WatchApi;", "watchApi", "isWatchBatteryStatusSatisfied", "(Lcom/google/android/libraries/wear/companion/watch/WatchApi;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/libraries/wear/common/communication/wearable/capability/CapabilityManager;", "capabilityManager", "", "getNodesWithCapability", "(Lcom/google/android/libraries/wear/common/communication/wearable/capability/CapabilityManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onOffBodyMetricsListener", "", "registerOnOffBodyMetricsListener", "(Ljava/lang/String;Lcom/google/android/libraries/wear/common/communication/wearable/common/SingleDataEventListener;)V", "unregisterOnOffBodyMetricsListener", "Lcom/google/android/gms/wearable/DataItem;", "usageDataItem", "processOnOffBodyData", "(Ljava/lang/String;Lcom/google/android/gms/wearable/DataItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioCoroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getIoCoroutineDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setIoCoroutineDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "getIoCoroutineDispatcher$annotations", "()V", "mainCoroutineDispatcher", "getMainCoroutineDispatcher", "setMainCoroutineDispatcher", "getMainCoroutineDispatcher$annotations", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/internal/DeviceUsageMetricsSyncRequestSender;", "deviceUsageMetricsSyncRequestSender", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/internal/DeviceUsageMetricsSyncRequestSender;", "getDeviceUsageMetricsSyncRequestSender", "()Lcom/google/android/libraries/wear/companion/deviceusagemetrics/internal/DeviceUsageMetricsSyncRequestSender;", "setDeviceUsageMetricsSyncRequestSender", "(Lcom/google/android/libraries/wear/companion/deviceusagemetrics/internal/DeviceUsageMetricsSyncRequestSender;)V", "Lcom/google/android/libraries/wear/companion/init/configuration/DeviceUsageMetricsSyncConfiguration;", "deviceUsageMetricsSyncConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/DeviceUsageMetricsSyncConfiguration;", "getDeviceUsageMetricsSyncConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/DeviceUsageMetricsSyncConfiguration;", "setDeviceUsageMetricsSyncConfiguration", "(Lcom/google/android/libraries/wear/companion/init/configuration/DeviceUsageMetricsSyncConfiguration;)V", "Lcom/google/android/libraries/wear/companion/watch/WatchApi;", "getWatchApi", "()Lcom/google/android/libraries/wear/companion/watch/WatchApi;", "setWatchApi", "(Lcom/google/android/libraries/wear/companion/watch/WatchApi;)V", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/internal/DeviceUsageMetricsDatabaseManager;", "deviceUsageMetricsDatabaseSyncManager", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/internal/DeviceUsageMetricsDatabaseManager;", "getDeviceUsageMetricsDatabaseSyncManager", "()Lcom/google/android/libraries/wear/companion/deviceusagemetrics/internal/DeviceUsageMetricsDatabaseManager;", "setDeviceUsageMetricsDatabaseSyncManager", "(Lcom/google/android/libraries/wear/companion/deviceusagemetrics/internal/DeviceUsageMetricsDatabaseManager;)V", "Lcom/google/android/libraries/wear/common/communication/wearable/data/RegisterableDataClient;", "registrableDataClient", "Lcom/google/android/libraries/wear/common/communication/wearable/data/RegisterableDataClient;", "getRegistrableDataClient", "()Lcom/google/android/libraries/wear/common/communication/wearable/data/RegisterableDataClient;", "setRegistrableDataClient", "(Lcom/google/android/libraries/wear/common/communication/wearable/data/RegisterableDataClient;)V", "getRegistrableDataClient$annotations", "Lcom/google/android/libraries/wear/common/communication/wearable/data/DataClientReader;", "dataClientReader", "Lcom/google/android/libraries/wear/common/communication/wearable/data/DataClientReader;", "getDataClientReader", "()Lcom/google/android/libraries/wear/common/communication/wearable/data/DataClientReader;", "setDataClientReader", "(Lcom/google/android/libraries/wear/common/communication/wearable/data/DataClientReader;)V", "Lcom/google/android/libraries/wear/common/communication/wearable/capability/CapabilityManager;", "getCapabilityManager", "()Lcom/google/android/libraries/wear/common/communication/wearable/capability/CapabilityManager;", "setCapabilityManager", "(Lcom/google/android/libraries/wear/common/communication/wearable/capability/CapabilityManager;)V", "WorkerSubcomponent", "Companion", "java.com.google.android.libraries.wear.companion.deviceusagemetrics.listener_listener"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DeviceUsageMetricsSyncWorker extends CoroutineWorker {
    public static final zzg zza = new zzg(null);
    private static final String zzk;
    private static final long zzl;
    public CoroutineDispatcher zzb;
    public CoroutineDispatcher zzc;
    public zzdbi zzd;
    public DeviceUsageMetricsSyncConfiguration zze;
    public WatchApi zzf;
    public zzdbh zzg;
    public zzbjj zzh;
    public zzbjd zzi;
    public zzbib zzj;

    static {
        String strZzb = zzbne.zzb("DevMetricsWorker");
        zzbni.zzb(strZzb);
        zzk = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzl = DurationKt.toDuration(5, DurationUnit.MINUTES);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceUsageMetricsSyncWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(Continuation continuation) {
        zzu zzuVar;
        if (continuation instanceof zzu) {
            zzuVar = (zzu) continuation;
            int i = zzuVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzuVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzuVar = new zzu(this, continuation);
            }
        }
        Object objZzi = zzuVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzuVar.zzc;
        boolean z = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzi);
            DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration = this.zze;
            WatchApi watchApi = null;
            if (deviceUsageMetricsSyncConfiguration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceUsageMetricsSyncConfiguration");
                deviceUsageMetricsSyncConfiguration = null;
            }
            if (deviceUsageMetricsSyncConfiguration.getRequirePeriodicSyncWatchOnCharging()) {
                WatchApi watchApi2 = this.zzf;
                if (watchApi2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("watchApi");
                } else {
                    watchApi = watchApi2;
                }
                zzuVar.zzc = 1;
                objZzi = zzi(watchApi, zzuVar);
                if (objZzi == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objZzi);
        if (!((Boolean) objZzi).booleanValue()) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        if (r7 != r9) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        if (r7 != r9) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c7, code lost:
    
        return r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007b -> B:25:0x007d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(WatchApi watchApi, Continuation continuation) {
        zzr zzrVar;
        Iterator it;
        String str;
        if (continuation instanceof zzr) {
            zzrVar = (zzr) continuation;
            int i = zzrVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzrVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzrVar = new zzr(this, continuation);
            }
        }
        Object objFirstOrNull = zzrVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzrVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFirstOrNull);
            zzq zzqVar = new zzq(watchApi.getPairedWatches().toFlow());
            zzrVar.zzd = 1;
            objFirstOrNull = FlowKt.firstOrNull(zzqVar, zzrVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) zzrVar.zza;
                ResultKt.throwOnFailure(objFirstOrNull);
                BatteryStatistics batteryStatistics = (BatteryStatistics) objFirstOrNull;
                if (batteryStatistics != null && (batteryStatistics.getBatteryLevel() > batteryStatistics.getLowBatteryLevel() || batteryStatistics.getBatteryStatus() == BatteryStatus.CHARGING)) {
                    return Boxing.boxBoolean(true);
                }
                if (it.hasNext()) {
                    Watch watch = (Watch) it.next();
                    long j = zzl;
                    zzs zzsVar = new zzs(watch, null);
                    zzrVar.zza = it;
                    zzrVar.zzd = 2;
                    objFirstOrNull = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzsVar, zzrVar);
                }
                str = zzk;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Skip device usage metrics periodic sync because watch battery level is low and not in charging.", 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str, it2.next());
                    }
                }
                return Boxing.boxBoolean(false);
            }
            ResultKt.throwOnFailure(objFirstOrNull);
        }
        List list = (List) objFirstOrNull;
        if (list != null) {
            it = list.iterator();
            if (it.hasNext()) {
            }
        }
        str = zzk;
        if (Log.isLoggable(str, 4)) {
        }
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(String str, zzbir zzbirVar) {
        String str2 = zzk;
        if (Log.isLoggable(str2, 4)) {
            DeviceUsageMetricsType deviceUsageMetricsType = DeviceUsageMetricsType.ON_OFF_BODY;
            StringBuilder sb = new StringBuilder(String.valueOf(deviceUsageMetricsType).length() + 38 + String.valueOf(str).length());
            sb.append("Registering listener for syncing ");
            sb.append(deviceUsageMetricsType);
            sb.append(" for ");
            sb.append(str);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        zzbjj zzbjjVarZza = zza();
        String strZza = zzaqc.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVarZza.zzc(str, strZza, zzbirVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzk(String str, zzbir zzbirVar) {
        String str2 = zzk;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            DeviceUsageMetricsType deviceUsageMetricsType = DeviceUsageMetricsType.ON_OFF_BODY;
            StringBuilder sb = new StringBuilder(String.valueOf(deviceUsageMetricsType).length() + 32 + String.valueOf(str).length());
            sb.append("Unregistering listener for ");
            sb.append(deviceUsageMetricsType);
            sb.append(" for ");
            sb.append(str);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.d(str2, it.next());
            }
        }
        zzbjj zzbjjVarZza = zza();
        String strZza = zzaqc.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVarZza.zzf(str, strZza, zzbirVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fb, code lost:
    
        if (r8.zza(r7, r0, r14, r2) != r1) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00fd -> B:24:0x006f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzl(String str, DataItem dataItem, Continuation continuation) {
        zzt zztVar;
        zzapd zzapdVarZzc;
        String str2;
        Iterator it;
        byte[] bArr;
        zzt zztVar2;
        zzapd zzapdVar;
        zzaox zzaoxVarZzb;
        zzapd zzapdVar2;
        DataItem dataItem2;
        if (continuation instanceof zzt) {
            zztVar = (zzt) continuation;
            int i = zztVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zztVar.zze = i - Integer.MIN_VALUE;
            } else {
                zztVar = new zzt(this, continuation);
            }
        }
        Object obj = zztVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zztVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                byte[] data = dataItem.getData();
                zzapdVarZzc = data != null ? zzapd.zzc(data) : null;
                if (zzapdVarZzc == null) {
                    String str3 = zzk;
                    if (Log.isLoggable(str3, 6)) {
                        Iterator<String> it2 = StringsKt.chunked("Usage data payload is null", 4064 - str3.length()).iterator();
                        while (it2.hasNext()) {
                            Log.e(str3, it2.next());
                        }
                    }
                    return Unit.INSTANCE;
                }
                str2 = str;
                it = zzapdVarZzc.zzb().iterator();
            } catch (zzjkj unused) {
                String str4 = zzk;
                if (Log.isLoggable(str4, 6)) {
                    Iterator<String> it3 = StringsKt.chunked("Unable to parse UsageData proto", 4064 - str4.length()).iterator();
                    while (it3.hasNext()) {
                        Log.e(str4, it3.next());
                    }
                }
                return Unit.INSTANCE;
            }
        } else if (i2 == 1) {
            it = (Iterator) zztVar.zzb;
            zzapdVar2 = zztVar.zzg;
            dataItem2 = (DataItem) zztVar.zza;
            str2 = zztVar.zzf;
            ResultKt.throwOnFailure(obj);
            bArr = (byte[]) obj;
            zzt zztVar3 = zztVar;
            zzapdVar = zzapdVar2;
            dataItem = dataItem2;
            zztVar2 = zztVar3;
            if (bArr != null) {
                try {
                } catch (zzjkj unused2) {
                    String str5 = zzk;
                    if (Log.isLoggable(str5, 6)) {
                        Iterator<String> it4 = StringsKt.chunked("Unable to parse OnBodyData proto", 4064 - str5.length()).iterator();
                        while (it4.hasNext()) {
                            Log.e(str5, it4.next());
                        }
                    }
                    zzapdVarZzc = zzapdVar;
                    zztVar = zztVar2;
                    if (it.hasNext()) {
                    }
                    return Unit.INSTANCE;
                }
                zzaoxVarZzb = zzaox.zzb(bArr);
            } else {
                zzaoxVarZzb = null;
            }
            if (zzaoxVarZzb == null) {
                String str6 = zzk;
                if (Log.isLoggable(str6, 6)) {
                    Iterator<String> it5 = StringsKt.chunked("OnBodyData payload is null", 4064 - str6.length()).iterator();
                    while (it5.hasNext()) {
                        Log.e(str6, it5.next());
                    }
                }
                return Unit.INSTANCE;
            }
            zzdbh zzdbhVar = this.zzg;
            if (zzdbhVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceUsageMetricsDatabaseSyncManager");
                zzdbhVar = null;
            }
            zztVar2.zzf = str2;
            zztVar2.zza = dataItem;
            zztVar2.zzg = zzapdVar;
            zztVar2.zzb = it;
            zztVar2.zze = 2;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) zztVar.zzb;
            zzapd zzapdVar3 = zztVar.zzg;
            DataItem dataItem3 = (DataItem) zztVar.zza;
            str2 = zztVar.zzf;
            ResultKt.throwOnFailure(obj);
            zzapdVarZzc = zzapdVar3;
            dataItem = dataItem3;
        }
        if (it.hasNext()) {
            DataItemAsset dataItemAsset = dataItem.getAssets().get((String) it.next());
            if (dataItemAsset != null) {
                zzbjd zzbjdVar = this.zzi;
                if (zzbjdVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataClientReader");
                    zzbjdVar = null;
                }
                zztVar.zzf = str2;
                zztVar.zza = dataItem;
                zztVar.zzg = zzapdVarZzc;
                zztVar.zzb = it;
                zztVar.zze = 1;
                Object objZzj = zzbjdVar.zzj(dataItemAsset, zztVar);
                if (objZzj != coroutine_suspended) {
                    dataItem2 = dataItem;
                    zzapdVar2 = zzapdVarZzc;
                    obj = objZzj;
                    bArr = (byte[]) obj;
                    zzt zztVar32 = zztVar;
                    zzapdVar = zzapdVar2;
                    dataItem = dataItem2;
                    zztVar2 = zztVar32;
                    if (bArr != null) {
                    }
                    if (zzaoxVarZzb == null) {
                    }
                }
                return coroutine_suspended;
            }
            zztVar2 = zztVar;
            zzapdVar = zzapdVarZzc;
            bArr = null;
            if (bArr != null) {
            }
            if (zzaoxVarZzb == null) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doWork(Continuation continuation) {
        zzl zzlVar;
        zzdss zzdssVar;
        if (continuation instanceof zzl) {
            zzlVar = (zzl) continuation;
            int i = zzlVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzlVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzlVar = new zzl(this, continuation);
            }
        }
        Object objWithContext = zzlVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzlVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            String str = zzk;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Start periodic device usage metrics sync from worker.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(DeviceUsageMetricsSyncWorker.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(this);
            CoroutineDispatcher coroutineDispatcher = this.zzb;
            if (coroutineDispatcher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ioCoroutineDispatcher");
                coroutineDispatcher = null;
            }
            zzn zznVar = new zzn(this, null);
            zzlVar.zzc = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, zznVar, zzlVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        ListenableWorker.Result result = (ListenableWorker.Result) objWithContext;
        String str2 = zzk;
        if (Log.isLoggable(str2, 4)) {
            new StringBuilder(String.valueOf(result).length() + 28);
            Objects.toString(result);
            Iterator<String> it2 = StringsKt.chunked("Device Metrics Sync Result: ".concat(String.valueOf(result)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        return result;
    }

    public final zzbjj zza() {
        zzbjj zzbjjVar = this.zzh;
        if (zzbjjVar != null) {
            return zzbjjVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registrableDataClient");
        return null;
    }
}
