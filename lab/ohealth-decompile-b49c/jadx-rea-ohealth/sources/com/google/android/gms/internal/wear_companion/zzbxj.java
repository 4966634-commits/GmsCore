package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.battery.BatteryModel;
import com.google.android.libraries.wear.companion.battery.BatteryStatistics;
import com.google.android.libraries.wear.companion.battery.BatteryStatus;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes3.dex */
public final class zzbxj extends zzbir implements BatteryModel {
    public static final zzbwx zza = new zzbwx(null);
    private static final String zzs = zzef.zza.zza();
    private static final String zzt = zzef.zzd.zza();
    private static final long zzu;
    private final CoroutineDispatcher zzb;
    private final zzbib zzc;
    private final zzbjd zzd;
    private final zzbjj zze;
    private final zzbxx zzf;
    private final String zzg;
    private final String[] zzh;
    private final zzbxy zzi;
    private final zzbpg zzj;
    private final zzboq zzk;
    private final Mutex zzl;
    private final AtomicBoolean zzm;
    private final AtomicInteger zzn;
    private Job zzo;
    private boolean zzp;
    private final zzbwy zzq;
    private final zzbwz zzr;
    private final zzbhg zzv;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzu = Duration.m6224getInWholeMillisecondsimpl(DurationKt.toDuration(2, DurationUnit.MINUTES));
    }

    public zzbxj(CoroutineDispatcher mainDispatcher, zzbhg clock, zzbib capabilityManager, zzbjd dataClientReader, zzbjj registerableDataClient, zzbxx batteryStatisticsMessageSender, zzbxt batteryStatisticsUpdateHandlerFactory, String nodeId) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        Intrinsics.checkNotNullParameter(batteryStatisticsMessageSender, "batteryStatisticsMessageSender");
        Intrinsics.checkNotNullParameter(batteryStatisticsUpdateHandlerFactory, "batteryStatisticsUpdateHandlerFactory");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zzb = mainDispatcher;
        this.zzv = clock;
        this.zzc = capabilityManager;
        this.zzd = dataClientReader;
        this.zze = registerableDataClient;
        this.zzf = batteryStatisticsMessageSender;
        this.zzg = nodeId;
        String strZza = zzbxz.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 10);
        sb.append("[Model] (");
        sb.append(nodeId);
        sb.append(")");
        this.zzh = zzbni.zza(strZza, sb.toString());
        this.zzi = batteryStatisticsUpdateHandlerFactory.zza(nodeId);
        this.zzj = new zzbpg(null);
        this.zzk = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbww
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzbxj.zzw(this.zza);
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbwv
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzbxj.zzx(this.zza);
            }
        }, null);
        this.zzl = MutexKt.Mutex$default(false, 1, null);
        this.zzm = new AtomicBoolean(false);
        this.zzn = new AtomicInteger();
        this.zzq = new zzbwy(this);
        this.zzr = new zzbwz(this);
    }

    private final void zzA() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("v2 refresh battery data", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzf.zza(this.zzg, zzbxw.zzb);
    }

    private final void zzB() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("start updates", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzbxh(this, null), 3, null);
    }

    private final void zzC() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("stop updates", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzbxi(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzD() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("v2 Starting capability listener", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbib zzbibVar = this.zzc;
        String BATTERY_API_V2_CAPABILITY = zzt;
        Intrinsics.checkNotNullExpressionValue(BATTERY_API_V2_CAPABILITY, "BATTERY_API_V2_CAPABILITY");
        zzbibVar.zze(BATTERY_API_V2_CAPABILITY, this.zzr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzE() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("v2 Stopping capability listener", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzc.zzf(this.zzr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public final void zzF(Long l) {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("v1 Starting battery statistics updates", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        if (!this.zzm.compareAndSet(false, true)) {
            throw new IllegalStateException("Polling already active. Stop the previous poll by calling stopBatteryStatisticsUpdates().");
        }
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str3 : StringsKt.chunked("v1 Registered for data events and messages", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.d(strArr[0], sb2.toString());
            }
        }
        this.zze.zzc(this.zzg, "/battery/blame/battery/sippers", this);
        this.zzo = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        refreshBatteryData();
        if (l != null) {
            this.zzi.zza(l.longValue());
        }
        this.zzi.zzb(zzbxw.zza);
        CoroutineDispatcher coroutineDispatcher = this.zzb;
        Job job = this.zzo;
        if (job == null) {
            Intrinsics.throwUninitializedPropertyAccessException("batteryStatusJob");
            job = null;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineDispatcher.plus(job)), coroutineDispatcher, null, new zzbxf(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public final void zzG() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("v2 Starting battery statistics updates", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbjj zzbjjVar = this.zze;
        String str3 = this.zzg;
        String BATTERY_STATS_PATH_V2 = zzs;
        Intrinsics.checkNotNullExpressionValue(BATTERY_STATS_PATH_V2, "BATTERY_STATS_PATH_V2");
        zzbjjVar.zzc(str3, BATTERY_STATS_PATH_V2, this.zzq);
        this.zzo = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        zzA();
        this.zzi.zzb(zzbxw.zzb);
        CoroutineDispatcher coroutineDispatcher = this.zzb;
        Job job = this.zzo;
        if (job == null) {
            Intrinsics.throwUninitializedPropertyAccessException("batteryStatusJob");
            job = null;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineDispatcher.plus(job)), null, null, new zzbxg(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public final void zzH() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("v1 Stopping battery statistics updates", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        if (!this.zzm.compareAndSet(true, false)) {
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str3 : StringsKt.chunked("v1 Not polling", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.w(strArr[0], sb2.toString());
                }
                return;
            }
            return;
        }
        zzbjj zzbjjVar = this.zze;
        String str5 = this.zzg;
        zzbjjVar.zzf(str5, "/battery/blame/battery/sippers", this);
        Job job = this.zzo;
        if (job == null) {
            Intrinsics.throwUninitializedPropertyAccessException("batteryStatusJob");
            job = null;
        }
        JobKt__JobKt.cancel$default(job, "batteryStatusJob v1 cancelled for ".concat(String.valueOf(str5)), null, 2, null);
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str6 : StringsKt.chunked("v1 Un-registered for data events and messages", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str7 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                sb3.append(str7);
                sb3.append(" ");
                sb3.append(str6);
                Log.d(strArr[0], sb3.toString());
            }
        }
        this.zzi.zzc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public final void zzI() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("v2 Stopping battery statistics updates", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbjj zzbjjVar = this.zze;
        String str3 = this.zzg;
        String BATTERY_STATS_PATH_V2 = zzs;
        Intrinsics.checkNotNullExpressionValue(BATTERY_STATS_PATH_V2, "BATTERY_STATS_PATH_V2");
        zzbjjVar.zzf(str3, BATTERY_STATS_PATH_V2, this);
        Job job = this.zzo;
        if (job == null) {
            Intrinsics.throwUninitializedPropertyAccessException("batteryStatusJob");
            job = null;
        }
        JobKt__JobKt.cancel$default(job, "batteryStatusJob v2 cancelled for ".concat(String.valueOf(str3)), null, 2, null);
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str4 : StringsKt.chunked("v2 Un-registered for data events and messages for", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str5 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb2.append(str5);
                sb2.append(" ");
                sb2.append(str4);
                Log.d(strArr[0], sb2.toString());
            }
        }
        this.zzi.zzc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c6, code lost:
    
        if (((com.google.android.gms.internal.wear_companion.zzbja) r12).zze(r2, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzJ(Continuation continuation) {
        zzbxc zzbxcVar;
        if (continuation instanceof zzbxc) {
            zzbxcVar = (zzbxc) continuation;
            int i = zzbxcVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbxcVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbxcVar = new zzbxc(this, continuation);
            }
        }
        Object objZzf = zzbxcVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbxcVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            String[] strArr = this.zzh;
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                for (String str : StringsKt.chunked("v2 Start fetching data", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.d(strArr[0], sb.toString());
                }
            }
            zzbjd zzbjdVar = this.zzd;
            String str3 = this.zzg;
            String BATTERY_STATS_PATH_V2 = zzs;
            Intrinsics.checkNotNullExpressionValue(BATTERY_STATS_PATH_V2, "BATTERY_STATS_PATH_V2");
            zzbxcVar.zzc = 1;
            objZzf = zzbjdVar.zzf(str3, BATTERY_STATS_PATH_V2, zzbxcVar);
            if (objZzf != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzf);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objZzf);
        zzbxd zzbxdVar = new zzbxd(this, null);
        zzbxcVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzK(DataItem dataItem) throws Exception {
        try {
            DataMap dataMapZzh = this.zzd.zzh(dataItem);
            zzdp zzdpVarZzb = zzdq.zzb();
            zzdpVarZzb.zzb(dataMapZzh);
            zzdq zzdqVarZza = zzdpVarZzb.zza();
            if (Math.abs(Instant.now().toEpochMilli() - (zzdqVarZza.zzc() ? zzdqVarZza.zzd() : 0L)) < zzu) {
                Intrinsics.checkNotNull(zzdqVarZza);
                zzM(zzdqVarZza);
                return;
            }
            String[] strArr = this.zzh;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("v1 Ignoring state battery data item", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
        } catch (Exception e) {
            if (!(e instanceof IllegalStateException) && !(e instanceof IndexOutOfBoundsException)) {
                throw e;
            }
            String[] strArr2 = this.zzh;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str3 : StringsKt.chunked("v1 Exception while parsing DataMap", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.e(strArr2[0], sb2.toString(), e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzL(DataItem dataItem) {
        byte[] data = dataItem.getData();
        if (data == null) {
            String[] strArr = this.zzh;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("v2 Received null data", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        try {
            zzdw zzdwVarZzl = zzdw.zzl(data);
            Intrinsics.checkNotNull(zzdwVarZzl);
            if (Math.abs(Instant.now().toEpochMilli() - (zzdwVarZzl.zzh() ? zzdwVarZzl.zzi() : 0L)) < zzu) {
                zzN(zzdwVarZzl);
                return;
            }
            String[] strArr2 = this.zzh;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str3 : StringsKt.chunked("v2 Ignoring state battery data item", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.i(strArr2[0], sb2.toString());
                }
            }
        } catch (zzjkj e) {
            String[] strArr3 = this.zzh;
            if (Log.isLoggable(strArr3[0], 6)) {
                for (String str5 : StringsKt.chunked("v2 Failed parsing proto", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str6 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.e(strArr3[0], sb3.toString(), e);
                }
            }
        }
    }

    private final void zzM(zzdq zzdqVar) {
        if (zzdqVar.zze()) {
            zzdr zzdrVarZzf = zzdqVar.zzf();
            String[] strArr = this.zzh;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                String string = zzdrVarZzf.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                for (String str2 : StringsKt.chunked("v1 Received WatchBatteryStatsInfo:\n".concat(String.valueOf(StringsKt.prependIndent(string, "    "))), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
            zzdo zzdoVarZzf = zzdrVarZzf.zzf();
            Intrinsics.checkNotNullExpressionValue(zzdoVarZzf, "getBatteryStatus(...)");
            zzdm zzdmVarZzg = zzdrVarZzf.zzg();
            Intrinsics.checkNotNullExpressionValue(zzdmVarZzg, "getPlugged(...)");
            BatteryStatus batteryStatusZza = zzbxv.zza(zzdoVarZzf, zzdmVarZzg);
            int iZze = zzdrVarZzf.zze();
            long jZzd = zzdrVarZzf.zzd() / 1000;
            long jZzc = zzdrVarZzf.zzc() / 1000;
            int iZza = zzdrVarZzf.zza();
            int iZzb = zzdrVarZzf.zzb();
            zzdn zzdnVarZzh = zzdrVarZzf.zzh();
            Intrinsics.checkNotNullExpressionValue(zzdnVarZzh, "getBatterySaverMode(...)");
            BatteryStatistics batteryStatistics = new BatteryStatistics(batteryStatusZza, iZze, jZzd, jZzc, iZza, iZzb, zzbxv.zzb(zzdnVarZzh));
            zzbpg zzbpgVar = this.zzj;
            if (Intrinsics.areEqual(zzbpgVar.zza(), batteryStatistics)) {
                String str4 = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                    int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                    new StringBuilder(batteryStatistics.toString().length() + 34);
                    batteryStatistics.toString();
                    for (String str5 : StringsKt.chunked("v1 stream source stats unchanged: ".concat(batteryStatistics.toString()), length2)) {
                        String str6 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb2.append(str6);
                        sb2.append(" ");
                        sb2.append(str5);
                        Log.d(strArr[0], sb2.toString());
                    }
                }
            } else {
                String str7 = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                    int length3 = (4063 - strArr[1].length()) - strArr[0].length();
                    new StringBuilder(batteryStatistics.toString().length() + 43);
                    batteryStatistics.toString();
                    for (String str8 : StringsKt.chunked("v1 Publishing to stream source, new stats: ".concat(batteryStatistics.toString()), length3)) {
                        String str9 = strArr[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                        sb3.append(str9);
                        sb3.append(" ");
                        sb3.append(str8);
                        Log.d(strArr[0], sb3.toString());
                    }
                }
                zzbpgVar.zzb(batteryStatistics);
            }
            zzboq zzboqVar = this.zzk;
            if (Intrinsics.areEqual(zzboqVar.zza(), batteryStatistics)) {
                String str10 = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str10, 3) : Log.isLoggable(str10, 4)) {
                    int length4 = (4063 - strArr[1].length()) - strArr[0].length();
                    new StringBuilder(batteryStatistics.toString().length() + 39);
                    batteryStatistics.toString();
                    for (String str11 : StringsKt.chunked("v1 Cold stream source stats unchanged: ".concat(batteryStatistics.toString()), length4)) {
                        String str12 = strArr[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                        sb4.append(str12);
                        sb4.append(" ");
                        sb4.append(str11);
                        Log.d(strArr[0], sb4.toString());
                    }
                    return;
                }
                return;
            }
            String str13 = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str13, 3) : Log.isLoggable(str13, 4)) {
                int length5 = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(batteryStatistics.toString().length() + 48);
                batteryStatistics.toString();
                for (String str14 : StringsKt.chunked("v1 Publishing to cold stream source, new stats: ".concat(batteryStatistics.toString()), length5)) {
                    String str15 = strArr[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                    sb5.append(str15);
                    sb5.append(" ");
                    sb5.append(str14);
                    Log.d(strArr[0], sb5.toString());
                }
            }
            zzboqVar.zzb(batteryStatistics);
        }
    }

    private final void zzN(zzdw zzdwVar) {
        BatteryStatus batteryStatus;
        String[] strArr = this.zzh;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String string = zzdwVar.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            for (String str2 : StringsKt.chunked("v2 Received WatchBatteryStatsInfo:\n".concat(String.valueOf(StringsKt.prependIndent(string, "    "))), length)) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzeh chargingStatus = zzdwVar.zzb();
        Intrinsics.checkNotNullExpressionValue(chargingStatus, "getChargingStatus(...)");
        zzej powerSourceType = zzdwVar.zzc();
        Intrinsics.checkNotNullExpressionValue(powerSourceType, "getPowerSourceType(...)");
        Intrinsics.checkNotNullParameter(chargingStatus, "chargingStatus");
        Intrinsics.checkNotNullParameter(powerSourceType, "powerSourceType");
        switch (zzbxu.zzf[powerSourceType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                if (chargingStatus == zzeh.CHARGING_STATUS_FULL) {
                    batteryStatus = BatteryStatus.FULL;
                    break;
                } else {
                    batteryStatus = BatteryStatus.CHARGING;
                    break;
                }
            case 5:
            case 6:
                switch (zzbxu.zze[chargingStatus.ordinal()]) {
                    case 1:
                        batteryStatus = BatteryStatus.CHARGING;
                        break;
                    case 2:
                        batteryStatus = BatteryStatus.DISCHARGING;
                        break;
                    case 3:
                        batteryStatus = BatteryStatus.NOT_CHARGING;
                        break;
                    case 4:
                        batteryStatus = BatteryStatus.FULL;
                        break;
                    case 5:
                    case 6:
                        batteryStatus = BatteryStatus.UNKNOWN;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
        BatteryStatus batteryStatus2 = batteryStatus;
        long jZzj = batteryStatus2 == BatteryStatus.CHARGING ? zzdwVar.zzj() : zzdwVar.zzk();
        int iZza = zzdwVar.zza();
        int iZzd = zzdwVar.zzd();
        int iZze = zzdwVar.zze();
        zzdt zzdtVarZzg = zzdwVar.zzg();
        Intrinsics.checkNotNullExpressionValue(zzdtVarZzg, "getBatterySaverMode(...)");
        BatteryStatistics batteryStatistics = new BatteryStatistics(batteryStatus2, iZza, jZzj, 0L, iZzd, iZze, zzbxv.zzc(zzdtVarZzg));
        zzboq zzboqVar = this.zzk;
        if (Intrinsics.areEqual(zzboqVar.zza(), batteryStatistics)) {
            String str4 = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(batteryStatistics.toString().length() + 39);
                batteryStatistics.toString();
                for (String str5 : StringsKt.chunked("v2 Cold stream source stats unchanged: ".concat(batteryStatistics.toString()), length2)) {
                    String str6 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb2.append(str6);
                    sb2.append(" ");
                    sb2.append(str5);
                    Log.d(strArr[0], sb2.toString());
                }
                return;
            }
            return;
        }
        String str7 = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
            int length3 = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(batteryStatistics.toString().length() + 48);
            batteryStatistics.toString();
            for (String str8 : StringsKt.chunked("v2 Publishing to cold stream source, new stats: ".concat(batteryStatistics.toString()), length3)) {
                String str9 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                sb3.append(str9);
                sb3.append(" ");
                sb3.append(str8);
                Log.d(strArr[0], sb3.toString());
            }
        }
        zzboqVar.zzb(batteryStatistics);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2 */
    private final void zzO(Boolean bool, Boolean bool2) {
        AtomicInteger atomicInteger;
        int i;
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(bool).length() + 45 + String.valueOf(bool2).length());
            sb.append("checkApiUsage, isOldApiUsed: ");
            sb.append(bool);
            sb.append(", isNewApiUsed: ");
            sb.append(bool2);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        Boolean bool3 = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(bool, bool3);
        ?? r11 = zAreEqual;
        if (Intrinsics.areEqual(bool2, bool3)) {
            r11 = (zAreEqual ? 1 : 0) | 16;
        }
        do {
            atomicInteger = this.zzn;
            i = atomicInteger.get();
        } while (!atomicInteger.compareAndSet(i, i | r11));
        if (atomicInteger.get() == 17) {
            IllegalStateException illegalStateException = new IllegalStateException();
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str3 : StringsKt.chunked("Both new and old APIs are used. Please use [batteryStatisticsColdStream] instead of [batteryStatistics].", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.w(strArr[0], sb3.toString(), illegalStateException);
                }
            }
        }
    }

    public static /* synthetic */ void zze(zzbxj zzbxjVar, Boolean bool, Boolean bool2, int i, Object obj) {
        if (1 == (i & 1)) {
            bool = null;
        }
        if ((i & 2) != 0) {
            bool2 = null;
        }
        zzbxjVar.zzO(bool, bool2);
    }

    public static /* synthetic */ Unit zzw(zzbxj zzbxjVar) {
        zzbxjVar.zzB();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzx(zzbxj zzbxjVar) {
        zzbxjVar.zzC();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzy() {
        this.zzi.zzd();
    }

    private final void zzz() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("v1 refresh battery data", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzf.zza(this.zzg, zzbxw.zza);
    }

    @Override // com.google.android.libraries.wear.companion.battery.BatteryModel
    public final ValueStream<BatteryStatistics> getBatteryStatistics() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("[Deprecated] get batteryStatistics", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
        zze(this, Boolean.TRUE, null, 2, null);
        refreshBatteryData();
        return this.zzj.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.battery.BatteryModel
    public final ValueStream<BatteryStatistics> getBatteryStatisticsColdStream() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("get batteryStatisticsColdStream", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zze(this, null, Boolean.TRUE, 1, null);
        return this.zzk.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.battery.BatteryModel
    public final void refreshBatteryData() {
        if (this.zzp) {
            zzA();
        } else {
            zzz();
        }
    }

    @Override // com.google.android.libraries.wear.companion.battery.BatteryModel
    public final void setUpdateIntervalInMillis(long j) {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 27);
            sb.append("setUpdateIntervalInMillis: ");
            sb.append(j);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        zze(this, null, Boolean.TRUE, 1, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzbxe(this, j, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.battery.BatteryModel
    public final void startBatteryStatisticsUpdates() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("[Deprecated] startBatteryStatisticsUpdates", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
        zze(this, Boolean.TRUE, null, 2, null);
        zzF(Long.valueOf(BatteryModel.INSTANCE.zza()));
    }

    @Override // com.google.android.libraries.wear.companion.battery.BatteryModel
    public final void stopBatteryStatisticsUpdates() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("[Deprecated] stopBatteryStatisticsUpdates", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
        zze(this, Boolean.TRUE, null, 2, null);
        zzH();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) throws Exception {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Received data event", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzy();
        DataItem dataItem = dataEvent.getDataItem();
        Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
        zzK(dataItem);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c1, code lost:
    
        if (((com.google.android.gms.internal.wear_companion.zzbja) r12).zze(r2, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(Continuation continuation) {
        zzbxa zzbxaVar;
        if (continuation instanceof zzbxa) {
            zzbxaVar = (zzbxa) continuation;
            int i = zzbxaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbxaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbxaVar = new zzbxa(this, continuation);
            }
        }
        Object objZzf = zzbxaVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbxaVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            String[] strArr = this.zzh;
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                for (String str : StringsKt.chunked("v1 Start fetching data", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.d(strArr[0], sb.toString());
                }
            }
            zzbjd zzbjdVar = this.zzd;
            String str3 = this.zzg;
            zzbxaVar.zzc = 1;
            objZzf = zzbjdVar.zzf(str3, "/battery/blame/battery/sippers", zzbxaVar);
            if (objZzf != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzf);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objZzf);
        zzbxb zzbxbVar = new zzbxb(this, null);
        zzbxaVar.zzc = 2;
    }

    @Override // com.google.android.libraries.wear.companion.battery.BatteryModel
    public final void startBatteryStatisticsUpdates(long j) {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("[Deprecated] startBatteryStatisticsUpdates", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
        zze(this, Boolean.TRUE, null, 2, null);
        zzF(Long.valueOf(j));
    }
}
