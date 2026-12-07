package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.deviceusagemetrics.DeviceUsageMetricsModel;
import com.google.android.libraries.wear.companion.deviceusagemetrics.common.DeviceUsageMetricsType;
import com.google.android.libraries.wear.companion.init.configuration.DeviceUsageMetricsSyncConfiguration;
import com.google.android.libraries.wear.companion.settings.notifications.App;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzdbb implements DeviceUsageMetricsModel {
    private static final zzdab zzi = new zzdab(null);
    private static final long zzs;
    public DeviceUsageMetricsSyncConfiguration zza;
    public zzbjj zzb;
    public zzbjd zzc;
    public zzdbi zzd;
    public zzbib zze;
    public zzgcz zzf;
    public com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzg;
    public zzdbh zzh;
    private final String zzj;
    private final CoroutineDispatcher zzk;
    private final String[] zzl;
    private final String[] zzm;
    private final String[] zzn;
    private final CoroutineScope zzo;
    private zzboq zzp;
    private zzboq zzq;
    private final zzbir zzr;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzs = Duration.m6227getInWholeSecondsimpl(DurationKt.toDuration(30, DurationUnit.MINUTES));
    }

    public zzdbb(String nodeId, CoroutineDispatcher mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zzj = nodeId;
        this.zzk = mainCoroutineDispatcher;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzl = zzbnfVar.zza("DeviceMetricsModel", sb.toString());
        StringBuilder sb2 = new StringBuilder(String.valueOf(nodeId).length() + 20);
        sb2.append("[");
        sb2.append(nodeId);
        sb2.append("][DiskUsageMetrics]");
        this.zzm = zzbnfVar.zza("DeviceMetricsModel", sb2.toString());
        StringBuilder sb3 = new StringBuilder(String.valueOf(nodeId).length() + 20);
        sb3.append("[");
        sb3.append(nodeId);
        sb3.append("][OnOffBodyMetrics]");
        this.zzn = zzbnfVar.zza("DeviceMetricsModel", sb3.toString());
        this.zzo = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher);
        this.zzr = new zzdak(this);
    }

    public static /* synthetic */ Unit zzB(zzdbb zzdbbVar, long j, long j2, zzbir zzbirVar) {
        BuildersKt__Builders_commonKt.launch$default(zzdbbVar.zzo, null, null, new zzdas(zzdbbVar, j, j2, zzbirVar, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzC(zzdbb zzdbbVar, zzbir zzbirVar) {
        zzdbbVar.zzU(zzbirVar);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzD(zzdbb zzdbbVar) {
        BuildersKt__Builders_commonKt.launch$default(zzdbbVar.zzo, null, null, new zzdaq(zzdbbVar, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzE(zzdbb zzdbbVar) {
        zzdbbVar.zzM();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x012d, code lost:
    
        if (zzJ(r2) == r3) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzF(Continuation continuation) {
        zzdao zzdaoVar;
        if (continuation instanceof zzdao) {
            zzdaoVar = (zzdao) continuation;
            int i = zzdaoVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdaoVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdaoVar = new zzdao(this, continuation);
            }
        }
        Object objZzG = zzdaoVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdaoVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzG);
            String str = this.zzj;
            zzdaoVar.zzc = 1;
            objZzG = zzG(str, zzdaoVar);
            if (objZzG != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzG);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objZzG);
        if (!((Boolean) objZzG).booleanValue()) {
            String[] strArr = this.zzm;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str2 : StringsKt.chunked("Device Metrics Sync Capability not present.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzN(DeviceUsageMetricsModel.FailureReason.UNAVAILABLE);
            return Unit.INSTANCE;
        }
        String[] strArr2 = this.zzm;
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str4 : StringsKt.chunked("Getting disk usage metrics", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str5 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb2.append(str5);
                sb2.append(" ");
                sb2.append(str4);
                Log.i(strArr2[0], sb2.toString());
            }
        }
        zzI();
        BuildersKt__Builders_commonKt.launch$default(this.zzo, null, null, new zzdap(this, null), 3, null);
        zzdaoVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzG(String str, Continuation continuation) {
        zzdav zzdavVar;
        if (continuation instanceof zzdav) {
            zzdavVar = (zzdav) continuation;
            int i = zzdavVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdavVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdavVar = new zzdav(this, continuation);
            }
        }
        zzdav zzdavVar2 = zzdavVar;
        Object objZzc = zzdavVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdavVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzbib zzbibVar = this.zze;
            if (zzbibVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("capabilityManager");
                zzbibVar = null;
            }
            String strZza = zzaqc.zzg.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            zzdavVar2.zzd = str;
            zzdavVar2.zzc = 1;
            objZzc = zzbibVar.zzc(strZza, false, zzdavVar2);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzdavVar2.zzd;
            ResultKt.throwOnFailure(objZzc);
        }
        String[] strArr = this.zzl;
        Set set = (Set) objZzc;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            boolean zContains = set.contains(str);
            StringBuilder sb = new StringBuilder(String.valueOf(zContains).length() + 41);
            sb.append("Device usage  metrics sync availability: ");
            sb.append(zContains);
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.i(strArr[0], sb2.toString());
            }
        }
        return Boxing.boxBoolean(set.contains(str));
    }

    private final void zzH(zzbir zzbirVar) {
        String[] strArr = this.zzn;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Registering listener for syncing on/off body metrics", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbjj zzbjjVarZza = zza();
        String str3 = this.zzj;
        String strZza = zzaqc.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVarZza.zzc(str3, strZza, zzbirVar);
    }

    private final void zzI() {
        String[] strArr = this.zzm;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Registering listener for syncing disk usage metrics", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbjj zzbjjVarZza = zza();
        String str3 = this.zzj;
        String strZza = zzaqc.zzd.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVarZza.zzc(str3, strZza, this.zzr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzJ(Continuation continuation) {
        zzdaz zzdazVar;
        if (continuation instanceof zzdaz) {
            zzdazVar = (zzdaz) continuation;
            int i = zzdazVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdazVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdazVar = new zzdaz(this, continuation);
            }
        }
        Object objZza = zzdazVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdazVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZza);
            zzdbi zzdbiVarZzc = zzc();
            String str = this.zzj;
            zzapr zzaprVar = zzapr.TYPE_DISK;
            zzdazVar.zzc = 1;
            objZza = zzdbiVarZzc.zza(str, zzaprVar, zzdazVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZza);
        }
        int i3 = zzdai.zza[((SuccessOrFailure) objZza).ordinal()];
        if (i3 == 1) {
            String[] strArr = this.zzm;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                DeviceUsageMetricsType deviceUsageMetricsType = DeviceUsageMetricsType.DISK_USAGE;
                StringBuilder sb = new StringBuilder(String.valueOf(deviceUsageMetricsType).length() + 96);
                sb.append("Sync response received for ");
                sb.append(deviceUsageMetricsType);
                sb.append(" - data item update operation successful. Waiting for data item sync.");
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb2.append(str3);
                    sb2.append(" ");
                    sb2.append(str2);
                    Log.i(strArr[0], sb2.toString());
                }
            }
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            String[] strArr2 = this.zzm;
            if (Log.isLoggable(strArr2[0], 4)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                DeviceUsageMetricsType deviceUsageMetricsType2 = DeviceUsageMetricsType.DISK_USAGE;
                StringBuilder sb3 = new StringBuilder(String.valueOf(deviceUsageMetricsType2).length() + 56);
                sb3.append("Sync response received for ");
                sb3.append(deviceUsageMetricsType2);
                sb3.append(" - Failed to update data item");
                for (String str4 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str5 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb4.append(str5);
                    sb4.append(" ");
                    sb4.append(str4);
                    Log.i(strArr2[0], sb4.toString());
                }
            }
            zzN(DeviceUsageMetricsModel.FailureReason.SYNC_FAILED);
            zzM();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00cd, code lost:
    
        if (((com.google.android.gms.internal.wear_companion.zzbja) r12).zzf(r2, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzK(Continuation continuation) {
        zzdam zzdamVar;
        if (continuation instanceof zzdam) {
            zzdamVar = (zzdam) continuation;
            int i = zzdamVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdamVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdamVar = new zzdam(this, continuation);
            }
        }
        Object objZzf = zzdamVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdamVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            String[] strArr = this.zzm;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Getting cached disk usage metrics for ".concat(String.valueOf(this.zzj)), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzbjd zzbjdVarZzb = zzb();
            String str3 = this.zzj;
            String strZza = zzaqc.zzd.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzdamVar.zzc = 1;
            objZzf = zzbjdVarZzb.zzf(str3, strZza, zzdamVar);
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
        zzdan zzdanVar = new zzdan(this, null);
        zzdamVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceUsageMetricsModel.DiskUsage zzL(zzaou zzaouVar) {
        ArrayList arrayList = new ArrayList();
        String[] strArr = this.zzm;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int size = zzaouVar.zzc().size();
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 29);
            sb.append("Size of App disk usage list: ");
            sb.append(size);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        for (zzaor zzaorVar : zzaouVar.zzc()) {
            zzgcz zzgczVar = this.zzf;
            if (zzgczVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("watchAppsModel");
                zzgczVar = null;
            }
            String strZza = zzaorVar.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getAppPackageName(...)");
            App appZza = zzgczVar.zza(strZza);
            if (appZza != null) {
                arrayList.add(new DeviceUsageMetricsModel.AppDiskUsage(appZza, zzaorVar.zzb(), zzaorVar.zzc()));
            }
        }
        return new DeviceUsageMetricsModel.DiskUsage(zzaouVar.zza(), zzaouVar.zzb(), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzM() {
        String[] strArr = this.zzm;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            DeviceUsageMetricsType deviceUsageMetricsType = DeviceUsageMetricsType.DISK_USAGE;
            new StringBuilder(String.valueOf(deviceUsageMetricsType).length() + 27);
            Objects.toString(deviceUsageMetricsType);
            for (String str : StringsKt.chunked("Unregistering listener for ".concat(String.valueOf(deviceUsageMetricsType)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbjj zzbjjVarZza = zza();
        String str3 = this.zzj;
        String strZza = zzaqc.zzd.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVarZza.zzf(str3, strZza, this.zzr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzN(DeviceUsageMetricsModel.FailureReason failureReason) {
        String[] strArr = this.zzm;
        if (Log.isLoggable(strArr[0], 6)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            DeviceUsageMetricsType deviceUsageMetricsType = DeviceUsageMetricsType.DISK_USAGE;
            StringBuilder sb = new StringBuilder(String.valueOf(deviceUsageMetricsType).length() + 51 + String.valueOf(failureReason).length() + 1);
            sb.append("MetricResponse Status for ");
            sb.append(deviceUsageMetricsType);
            sb.append(": Failure(failureReason: ");
            sb.append(failureReason);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.e(strArr[0], sb2.toString());
            }
        }
        zzboq zzboqVar = this.zzp;
        if (zzboqVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diskUsageMetricsSource");
            zzboqVar = null;
        }
        zzboqVar.zzb(new DeviceUsageMetricsModel.MetricsResponse(new DeviceUsageMetricsModel.MetricsResponse.Status.Failure(failureReason), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzO(long j, long j2, boolean z, Continuation continuation) {
        zzdau zzdauVar;
        boolean z2 = z;
        if (continuation instanceof zzdau) {
            zzdauVar = (zzdau) continuation;
            int i = zzdauVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdauVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdauVar = new zzdau(this, continuation);
            }
        }
        zzdau zzdauVar2 = zzdauVar;
        Object objZzS = zzdauVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdauVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzS);
            String[] strArr = this.zzn;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                String str = this.zzj;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 49 + String.valueOf(str).length());
                sb.append("Getting cached on/off body metrics isFinal: ");
                sb.append(z2);
                sb.append(" for ");
                sb.append(str);
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb2.append(str3);
                    sb2.append(" ");
                    sb2.append(str2);
                    Log.i(strArr[0], sb2.toString());
                }
            }
            zzdauVar2.zza = z2;
            zzdauVar2.zzd = 1;
            objZzS = zzS(j, j2, zzdauVar2);
            if (objZzS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = zzdauVar2.zza;
            ResultKt.throwOnFailure(objZzS);
        }
        List list = (List) objZzS;
        if (list.isEmpty()) {
            String[] strArr2 = this.zzn;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str4 : StringsKt.chunked("Cached data not present for the specified date range", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str5 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb3.append(str5);
                    sb3.append(" ");
                    sb3.append(str4);
                    Log.i(strArr2[0], sb3.toString());
                }
            }
            if (z2) {
                zzW(DeviceUsageMetricsModel.FailureReason.NO_CACHED_DATA);
            }
            return Unit.INSTANCE;
        }
        String[] strArr3 = this.zzn;
        String str6 = strArr3[0];
        if (zzbne.zza() ? Log.isLoggable(str6, 3) : Log.isLoggable(str6, 4)) {
            for (String str7 : StringsKt.chunked("MetricResponse Status: Cached(isFinal: true)", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                String str8 = strArr3[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                sb4.append(str8);
                sb4.append(" ");
                sb4.append(str7);
                Log.d(strArr3[0], sb4.toString());
            }
        }
        zzboq zzboqVar = this.zzq;
        if (zzboqVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onOffBodyMetricsSource");
            zzboqVar = null;
        }
        zzboqVar.zzb(new DeviceUsageMetricsModel.MetricsResponse(new DeviceUsageMetricsModel.MetricsResponse.Status.Cached(z2), list));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01ee, code lost:
    
        if (r0.zzR(r11, r6) == r7) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0209, code lost:
    
        if (r0.zzO(r9, r4, true, r6) == r7) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0286, code lost:
    
        if (zzO(r1, r3, true, r6) == r7) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x02a4, code lost:
    
        if (r0.zzR(r2, r6) != r7) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzP(long j, long j2, zzbir zzbirVar, Continuation continuation) {
        zzdat zzdatVar;
        zzbir zzbirVar2;
        Object objZzQ;
        long j3;
        long j4;
        Long l;
        Object objZzG;
        zzbir zzbirVar3;
        char c;
        Object obj;
        zzbir zzbirVar4;
        zzdbb zzdbbVar = this;
        if (continuation instanceof zzdat) {
            zzdatVar = (zzdat) continuation;
            int i = zzdatVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdatVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzdatVar = new zzdat(zzdbbVar, continuation);
            }
        }
        zzdat zzdatVar2 = zzdatVar;
        Object obj2 = zzdatVar2.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (zzdatVar2.zzf) {
            case 0:
                ResultKt.throwOnFailure(obj2);
                zzbirVar2 = zzbirVar;
                zzdatVar2.zzc = zzbirVar2;
                zzdatVar2.zza = j;
                zzdatVar2.zzb = j2;
                zzdatVar2.zzf = 1;
                objZzQ = zzdbbVar.zzQ("ON_OFF_BODY", zzdatVar2);
                if (objZzQ != coroutine_suspended) {
                    j3 = j;
                    j4 = j2;
                    String str = zzdbbVar.zzj;
                    l = (Long) objZzQ;
                    zzdatVar2.zzc = zzbirVar2;
                    zzdatVar2.zzg = l;
                    zzdatVar2.zza = j3;
                    zzdatVar2.zzb = j4;
                    zzdatVar2.zzf = 2;
                    objZzG = zzdbbVar.zzG(str, zzdatVar2);
                    if (objZzG != coroutine_suspended) {
                        zzbirVar3 = zzbirVar2;
                        obj2 = objZzG;
                        if (((Boolean) obj2).booleanValue()) {
                            String[] strArr = zzdbbVar.zzn;
                            if (Log.isLoggable(strArr[0], 4)) {
                                for (String str2 : StringsKt.chunked("Device Metrics Sync Capability not present.", (4063 - strArr[1].length()) - strArr[0].length())) {
                                    String str3 = strArr[1];
                                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                                    sb.append(str3);
                                    sb.append(" ");
                                    sb.append(str2);
                                    Log.i(strArr[0], sb.toString());
                                }
                            }
                            zzdbbVar.zzW(DeviceUsageMetricsModel.FailureReason.UNAVAILABLE);
                            return Unit.INSTANCE;
                        }
                        if (j3 > j4) {
                            String[] strArr2 = zzdbbVar.zzn;
                            if (Log.isLoggable(strArr2[0], 6)) {
                                for (String str4 : StringsKt.chunked("Error: start time cannot be greater than end time", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                                    String str5 = strArr2[1];
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                                    sb2.append(str5);
                                    sb2.append(" ");
                                    sb2.append(str4);
                                    Log.e(strArr2[0], sb2.toString());
                                }
                            }
                            zzdbbVar.zzW(DeviceUsageMetricsModel.FailureReason.INVALID_INPUT);
                            return Unit.INSTANCE;
                        }
                        String[] strArr3 = zzdbbVar.zzn;
                        if (Log.isLoggable(strArr3[0], 4)) {
                            c = 0;
                            for (String str6 : StringsKt.chunked("Getting on/off body metrics", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                                String str7 = strArr3[1];
                                StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                                sb3.append(str7);
                                sb3.append(" ");
                                sb3.append(str6);
                                Log.i(strArr3[0], sb3.toString());
                            }
                        } else {
                            c = 0;
                        }
                        zzdbbVar.zzH(zzbirVar3);
                        long epochSecond = Instant.now().getEpochSecond();
                        if (l == null) {
                            zzdatVar2.zzc = null;
                            zzdatVar2.zzg = null;
                            zzdatVar2.zzf = 3;
                            break;
                        } else if (j4 <= l.longValue()) {
                            zzdatVar2.zzc = null;
                            zzdatVar2.zzg = null;
                            zzdatVar2.zzf = 4;
                            break;
                        } else {
                            long j5 = j4;
                            long j6 = j3;
                            if (epochSecond - l.longValue() < zzs) {
                                if (Log.isLoggable(strArr3[c], 4)) {
                                    for (String str8 : StringsKt.chunked("30 minute threshold not met: Fetching data from cache", (4063 - strArr3[1].length()) - strArr3[c].length())) {
                                        String str9 = strArr3[1];
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                                        sb4.append(str9);
                                        sb4.append(" ");
                                        sb4.append(str8);
                                        Log.i(strArr3[c], sb4.toString());
                                    }
                                }
                                zzdatVar2.zzc = null;
                                zzdatVar2.zzg = null;
                                zzdatVar2.zzf = 5;
                                break;
                            } else {
                                obj = null;
                                zzdatVar2.zzc = zzbirVar3;
                                zzdatVar2.zzg = null;
                                zzdatVar2.zzf = 6;
                                zzdbbVar = this;
                                if (zzdbbVar.zzO(j6, j5, false, zzdatVar2) != coroutine_suspended) {
                                    zzbirVar4 = zzbirVar3;
                                    zzdatVar2.zzc = obj;
                                    zzdatVar2.zzf = 7;
                                    break;
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                j4 = zzdatVar2.zzb;
                j3 = zzdatVar2.zza;
                zzbir zzbirVar5 = (zzbir) zzdatVar2.zzc;
                ResultKt.throwOnFailure(obj2);
                objZzQ = obj2;
                zzbirVar2 = zzbirVar5;
                String str10 = zzdbbVar.zzj;
                l = (Long) objZzQ;
                zzdatVar2.zzc = zzbirVar2;
                zzdatVar2.zzg = l;
                zzdatVar2.zza = j3;
                zzdatVar2.zzb = j4;
                zzdatVar2.zzf = 2;
                objZzG = zzdbbVar.zzG(str10, zzdatVar2);
                if (objZzG != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                j4 = zzdatVar2.zzb;
                j3 = zzdatVar2.zza;
                l = zzdatVar2.zzg;
                zzbirVar3 = (zzbir) zzdatVar2.zzc;
                ResultKt.throwOnFailure(obj2);
                if (((Boolean) obj2).booleanValue()) {
                }
                break;
            case 3:
            case 4:
            case 5:
            case 7:
                ResultKt.throwOnFailure(obj2);
                return Unit.INSTANCE;
            case 6:
                zzbirVar4 = (zzbir) zzdatVar2.zzc;
                ResultKt.throwOnFailure(obj2);
                obj = null;
                zzdatVar2.zzc = obj;
                zzdatVar2.zzf = 7;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzQ(String str, Continuation continuation) {
        zzdar zzdarVar;
        if (continuation instanceof zzdar) {
            zzdarVar = (zzdar) continuation;
            int i = zzdarVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdarVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdarVar = new zzdar(this, continuation);
            }
        }
        Object objZzc = zzdarVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdarVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzaVarZzd = zzd();
            String str2 = this.zzj;
            zzdarVar.zzc = 1;
            objZzc = zzaVarZzd.zzc(str2, str, zzdarVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzc);
        }
        com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzn zznVar = (com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzn) objZzc;
        Long lBoxLong = zznVar != null ? Boxing.boxLong(zznVar.zzc()) : null;
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(lBoxLong).length() + 27);
            for (String str3 : StringsKt.chunked("Last synced timestamp sec: ".concat(String.valueOf(lBoxLong)), length)) {
                String str4 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb.append(str4);
                sb.append(" ");
                sb.append(str3);
                Log.i(strArr[0], sb.toString());
            }
        }
        return lBoxLong;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzR(zzbir zzbirVar, Continuation continuation) {
        zzdba zzdbaVar;
        if (continuation instanceof zzdba) {
            zzdbaVar = (zzdba) continuation;
            int i = zzdbaVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdbaVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdbaVar = new zzdba(this, continuation);
            }
        }
        Object objZza = zzdbaVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdbaVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZza);
            zzdbi zzdbiVarZzc = zzc();
            String str = this.zzj;
            zzapr zzaprVar = zzapr.TYPE_ON_OFF_BODY;
            zzdbaVar.zza = zzbirVar;
            zzdbaVar.zzd = 1;
            objZza = zzdbiVarZzc.zza(str, zzaprVar, zzdbaVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbirVar = (zzbir) zzdbaVar.zza;
            ResultKt.throwOnFailure(objZza);
        }
        int i3 = zzdai.zza[((SuccessOrFailure) objZza).ordinal()];
        if (i3 == 1) {
            String[] strArr = this.zzn;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                DeviceUsageMetricsType deviceUsageMetricsType = DeviceUsageMetricsType.ON_OFF_BODY;
                StringBuilder sb = new StringBuilder(String.valueOf(deviceUsageMetricsType).length() + 91);
                sb.append("Response received for ");
                sb.append(deviceUsageMetricsType);
                sb.append(" - data item update operation successful. Waiting for data item sync.");
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb2.append(str3);
                    sb2.append(" ");
                    sb2.append(str2);
                    Log.i(strArr[0], sb2.toString());
                }
            }
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            String[] strArr2 = this.zzn;
            if (Log.isLoggable(strArr2[0], 4)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                DeviceUsageMetricsType deviceUsageMetricsType2 = DeviceUsageMetricsType.ON_OFF_BODY;
                StringBuilder sb3 = new StringBuilder(String.valueOf(deviceUsageMetricsType2).length() + 51);
                sb3.append("Response received for ");
                sb3.append(deviceUsageMetricsType2);
                sb3.append(" - Failed to update data item");
                for (String str4 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str5 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb4.append(str5);
                    sb4.append(" ");
                    sb4.append(str4);
                    Log.i(strArr2[0], sb4.toString());
                }
            }
            zzW(DeviceUsageMetricsModel.FailureReason.SYNC_FAILED);
            zzU(zzbirVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzS(long j, long j2, Continuation continuation) {
        zzdal zzdalVar;
        if (continuation instanceof zzdal) {
            zzdalVar = (zzdal) continuation;
            int i = zzdalVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdalVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdalVar = new zzdal(this, continuation);
            }
        }
        zzdal zzdalVar2 = zzdalVar;
        Object objZzd = zzdalVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdalVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            long j3 = zzs;
            long j4 = j - (j % j3);
            long j5 = j2 % j3;
            long j6 = j2 - j5;
            if (j5 <= 0) {
                j3 = 0;
            }
            com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzaVarZzd = zzd();
            String str = this.zzj;
            zzdalVar2.zzc = 1;
            objZzd = zzaVarZzd.zzd(str, j4, j3 + j6, zzdalVar2);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzd);
        }
        String[] strArr = this.zzl;
        List list = (List) objZzd;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int size = list.size();
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 32);
            sb.append("Size of cached records fetched: ");
            sb.append(size);
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.i(strArr[0], sb2.toString());
            }
        }
        List<com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzo zzoVar : list2) {
            arrayList.add(new DeviceUsageMetricsModel.OnOffBodyMetrics(zzoVar.zzb(), zzs + zzoVar.zzb(), zzoVar.zzc()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00f4, code lost:
    
        r0 = r0;
        r10 = r16;
        r7 = 2;
        r8 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fa A[Catch: zzjkj -> 0x0147, TryCatch #0 {zzjkj -> 0x0147, blocks: (B:18:0x004f, B:38:0x00f4, B:40:0x00fa, B:42:0x010c, B:45:0x012d, B:47:0x0131, B:50:0x013a, B:52:0x013e, B:22:0x006f, B:25:0x0079, B:27:0x007f, B:30:0x0087, B:32:0x0091, B:33:0x00aa, B:35:0x00b0, B:37:0x00e3), top: B:85:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0186 A[Catch: zzjkj -> 0x016b, TryCatch #1 {zzjkj -> 0x016b, blocks: (B:57:0x014c, B:65:0x017b, B:67:0x0186, B:68:0x019f, B:70:0x01a5), top: B:86:0x014c }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v15 */
    /* JADX WARN: Type inference failed for: r28v16 */
    /* JADX WARN: Type inference failed for: r2v25, types: [com.google.android.gms.internal.wear_companion.zzapd, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0160 -> B:20:0x0058). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzT(DataItem dataItem, long j, long j2, Continuation continuation) {
        zzday zzdayVar;
        int i;
        ?? r28;
        boolean z;
        long j3;
        long j4;
        Iterator it;
        zzday zzdayVar2;
        zzapd zzapdVar;
        DataItem dataItem2;
        int i2;
        String[] strArr;
        boolean z2;
        long j5;
        long j6;
        DataItem dataItem3;
        zzapd zzapdVar2;
        Iterator it2;
        byte[] bArr;
        zzaox zzaoxVarZzb;
        if (continuation instanceof zzday) {
            zzdayVar = (zzday) continuation;
            int i3 = zzdayVar.zzg;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzdayVar.zzg = i3 - Integer.MIN_VALUE;
            } else {
                zzdayVar = new zzday(this, continuation);
            }
        }
        Object obj = zzdayVar.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzdayVar.zzg;
        int i5 = 2;
        zzdbh zzdbhVar = null;
        int i6 = 1;
        try {
            if (i4 == 0) {
                z = false;
                ResultKt.throwOnFailure(obj);
                byte[] data = dataItem.getData();
                zzapd zzapdVarZzc = data != null ? zzapd.zzc(data) : null;
                if (zzapdVarZzc != null) {
                    j3 = j;
                    j4 = j2;
                    it = zzapdVarZzc.zzb().iterator();
                    zzdayVar2 = zzdayVar;
                    zzapdVar = zzapdVarZzc;
                    dataItem2 = dataItem;
                    if (!it.hasNext()) {
                    }
                    return coroutine_suspended;
                }
                String[] strArr2 = this.zzn;
                if (Log.isLoggable(strArr2[0], 6)) {
                    for (String str : StringsKt.chunked("Usage data payload is null", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str2 = strArr2[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.e(strArr2[0], sb.toString());
                    }
                }
                return null;
            }
            if (i4 == 1) {
                z2 = false;
                j6 = zzdayVar.zzd;
                j5 = zzdayVar.zzc;
                it2 = (Iterator) zzdayVar.zzb;
                zzapdVar2 = zzdayVar.zzh;
                dataItem3 = (DataItem) zzdayVar.zza;
                ResultKt.throwOnFailure(obj);
                bArr = (byte[]) obj;
                if (bArr != null) {
                }
                i2 = i6;
                Iterator it3 = it2;
                zzdayVar2 = zzdayVar;
                zzapdVar = zzapdVar2;
                it = it3;
                long j7 = j5;
                j4 = j6;
                j3 = j7;
                dataItem2 = dataItem3;
                z = z2;
                strArr = this.zzn;
                if (Log.isLoggable(strArr[z ? 1 : 0], 5)) {
                }
                if (!it.hasNext()) {
                }
                return coroutine_suspended;
            }
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            j6 = zzdayVar.zzd;
            j5 = zzdayVar.zzc;
            Iterator it4 = (Iterator) zzdayVar.zzb;
            z = false;
            zzapd zzapdVar3 = zzdayVar.zzh;
            DataItem dataItem4 = (DataItem) zzdayVar.zza;
            ResultKt.throwOnFailure(obj);
            dataItem2 = dataItem4;
            i = 1;
            it = it4;
            zzdayVar2 = zzdayVar;
            zzapdVar = zzapdVar3;
            long j8 = j5;
            j4 = j6;
            j3 = j8;
            i6 = i;
            if (!it.hasNext()) {
                DataItemAsset dataItemAsset = dataItem2.getAssets().get((String) it.next());
                if (dataItemAsset != null) {
                    zzbjd zzbjdVarZzb = zzb();
                    zzdayVar2.zza = dataItem2;
                    zzdayVar2.zzh = zzapdVar;
                    zzdayVar2.zzb = it;
                    zzdayVar2.zzc = j3;
                    zzdayVar2.zzd = j4;
                    zzdayVar2.zzg = i6;
                    Object objZzj = zzbjdVarZzb.zzj(dataItemAsset, zzdayVar2);
                    if (objZzj != coroutine_suspended) {
                        Iterator it5 = it;
                        zzapdVar2 = zzapdVar;
                        zzdayVar = zzdayVar2;
                        it2 = it5;
                        long j9 = j4;
                        j5 = j3;
                        j6 = j9;
                        dataItem3 = dataItem2;
                        obj = objZzj;
                        z2 = z;
                        bArr = (byte[]) obj;
                        if (bArr != null || (zzaoxVarZzb = zzaox.zzb(bArr)) == null) {
                            i2 = i6;
                            Iterator it32 = it2;
                            zzdayVar2 = zzdayVar;
                            zzapdVar = zzapdVar2;
                            it = it32;
                            long j72 = j5;
                            j4 = j6;
                            j3 = j72;
                            dataItem2 = dataItem3;
                            z = z2;
                            strArr = this.zzn;
                            if (Log.isLoggable(strArr[z ? 1 : 0], 5)) {
                                for (String str3 : StringsKt.chunked("OnBodyData payload is null", (4063 - strArr[i2].length()) - strArr[z ? 1 : 0].length())) {
                                    String str4 = strArr[i2];
                                    DataItem dataItem5 = dataItem2;
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                                    sb2.append(str4);
                                    sb2.append(" ");
                                    sb2.append(str3);
                                    Log.w(strArr[z ? 1 : 0], sb2.toString());
                                    dataItem2 = dataItem5;
                                }
                                dataItem2 = dataItem2;
                                i6 = i2;
                                i5 = 2;
                                zzdbhVar = null;
                            } else {
                                dataItem2 = dataItem2;
                                i6 = i2;
                                i5 = 2;
                                zzdbhVar = null;
                            }
                            if (!it.hasNext()) {
                                ?? r2 = zzdbhVar;
                                zzdayVar2.zza = r2;
                                zzdayVar2.zzh = r2;
                                zzdayVar2.zzb = r2;
                                zzdayVar2.zzg = 3;
                                Object objZzS = zzS(j3, j4, zzdayVar2);
                                if (objZzS != coroutine_suspended) {
                                    return objZzS;
                                }
                            }
                        } else {
                            try {
                                zzdbh zzdbhVar2 = this.zzh;
                                if (zzdbhVar2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("deviceUsageMetricsDatabaseManager");
                                    zzdbhVar2 = zzdbhVar;
                                }
                                String str5 = this.zzj;
                                zzdayVar.zza = dataItem3;
                                zzdayVar.zzh = zzapdVar2;
                                zzdayVar.zzb = it2;
                                zzdayVar.zzc = j5;
                                zzdayVar.zzd = j6;
                                zzdayVar.zzg = i5;
                                if (zzdbhVar2.zza(str5, zzapdVar2, zzaoxVarZzb, zzdayVar) != coroutine_suspended) {
                                    Iterator it6 = it2;
                                    zzdayVar2 = zzdayVar;
                                    zzapdVar = zzapdVar2;
                                    it = it6;
                                    dataItem2 = dataItem3;
                                    z = z2;
                                    long j82 = j5;
                                    j4 = j6;
                                    j3 = j82;
                                    i6 = i;
                                    if (!it.hasNext()) {
                                    }
                                }
                            } catch (zzjkj e) {
                                e = e;
                                r28 = z2;
                                String[] strArr3 = this.zzn;
                                if (!Log.isLoggable(strArr3[r28], 6)) {
                                    return null;
                                }
                                for (String str6 : StringsKt.chunked("Unable to parse proto", (4063 - strArr3[i].length()) - strArr3[r28].length())) {
                                    String str7 = strArr3[i];
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                                    sb3.append(str7);
                                    sb3.append(" ");
                                    sb3.append(str6);
                                    Log.e(strArr3[r28], sb3.toString(), e);
                                }
                                return null;
                            }
                            i = i6;
                        }
                    }
                } else {
                    i2 = i6;
                    z = z;
                    strArr = this.zzn;
                    if (Log.isLoggable(strArr[z ? 1 : 0], 5)) {
                    }
                    if (!it.hasNext()) {
                    }
                }
            }
            return coroutine_suspended;
        } catch (zzjkj e2) {
            e = e2;
            i = 1;
            r28 = continuation;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzU(zzbir zzbirVar) {
        String[] strArr = this.zzn;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            DeviceUsageMetricsType deviceUsageMetricsType = DeviceUsageMetricsType.ON_OFF_BODY;
            new StringBuilder(String.valueOf(deviceUsageMetricsType).length() + 27);
            Objects.toString(deviceUsageMetricsType);
            for (String str : StringsKt.chunked("Unregistering listener for ".concat(String.valueOf(deviceUsageMetricsType)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzbjj zzbjjVarZza = zza();
        String str3 = this.zzj;
        String strZza = zzaqc.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVarZza.zzf(str3, strZza, zzbirVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzV(List list) {
        zzboq zzboqVar = this.zzq;
        zzboq zzboqVar2 = null;
        if (zzboqVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onOffBodyMetricsSource");
            zzboqVar = null;
        }
        DeviceUsageMetricsModel.MetricsResponse metricsResponse = (DeviceUsageMetricsModel.MetricsResponse) zzboqVar.zza();
        if ((metricsResponse != null ? metricsResponse.getZza() : null) instanceof DeviceUsageMetricsModel.MetricsResponse.Status.Success) {
            String[] strArr = this.zzn;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("MetricResponse Status already set to Success", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        String[] strArr2 = this.zzn;
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str3 : StringsKt.chunked("MetricResponse Status: Success", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr2[0], sb2.toString());
            }
        }
        zzboq zzboqVar3 = this.zzq;
        if (zzboqVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onOffBodyMetricsSource");
        } else {
            zzboqVar2 = zzboqVar3;
        }
        zzboqVar2.zzb(new DeviceUsageMetricsModel.MetricsResponse(DeviceUsageMetricsModel.MetricsResponse.Status.Success.INSTANCE, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzW(DeviceUsageMetricsModel.FailureReason failureReason) {
        zzboq zzboqVar = this.zzq;
        if (zzboqVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onOffBodyMetricsSource");
            zzboqVar = null;
        }
        DeviceUsageMetricsModel.MetricsResponse metricsResponse = (DeviceUsageMetricsModel.MetricsResponse) zzboqVar.zza();
        if ((metricsResponse != null ? metricsResponse.getZza() : null) instanceof DeviceUsageMetricsModel.MetricsResponse.Status.Failure) {
            String[] strArr = this.zzn;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("MetricResponse Status already set to Failure", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        String[] strArr2 = this.zzn;
        if (Log.isLoggable(strArr2[0], 6)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            DeviceUsageMetricsType deviceUsageMetricsType = DeviceUsageMetricsType.ON_OFF_BODY;
            StringBuilder sb2 = new StringBuilder(String.valueOf(deviceUsageMetricsType).length() + 51 + String.valueOf(failureReason).length() + 1);
            sb2.append("MetricResponse Status for ");
            sb2.append(deviceUsageMetricsType);
            sb2.append(": Failure(failureReason: ");
            sb2.append(failureReason);
            sb2.append(")");
            for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                String str4 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.e(strArr2[0], sb3.toString());
            }
        }
        zzboq zzboqVar2 = this.zzq;
        if (zzboqVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onOffBodyMetricsSource");
            zzboqVar2 = null;
        }
        zzboqVar2.zzb(new DeviceUsageMetricsModel.MetricsResponse(new DeviceUsageMetricsModel.MetricsResponse.Status.Failure(failureReason), null));
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.DeviceUsageMetricsModel
    public final SingleValueStream<Boolean> getDeviceUsageMetricsSyncAvailability() {
        zzbpe zzbpeVar = new zzbpe(null);
        DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration = this.zza;
        if (deviceUsageMetricsSyncConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceUsageMetricsSyncConfiguration");
            deviceUsageMetricsSyncConfiguration = null;
        }
        if (deviceUsageMetricsSyncConfiguration.getDeviceUsageMetricsSyncEnabled()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzk), null, null, new zzdaj(this, zzbpeVar, null), 3, null);
        } else {
            String[] strArr = this.zzl;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("deviceUsageMetricsSyncEnabled: false", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
            zzbpeVar.zzb(Boolean.FALSE);
        }
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.DeviceUsageMetricsModel
    public final ValueStream<DeviceUsageMetricsModel.MetricsResponse<DeviceUsageMetricsModel.DiskUsage>> getDiskUsageMetrics() {
        zzboq zzboqVar = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdad
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzdbb.zzD(this.zza);
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdae
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzdbb.zzE(this.zza);
            }
        }, null);
        this.zzp = zzboqVar;
        return zzboqVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.DeviceUsageMetricsModel
    public final ValueStream<DeviceUsageMetricsModel.MetricsResponse<List<DeviceUsageMetricsModel.OnOffBodyMetrics>>> getOnOffBodyMetrics(final long j, final long j2) {
        final zzdax zzdaxVar = new zzdax(this, j, j2);
        zzboq zzboqVar = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdaf
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzdbb.zzB(this.zza, j, j2, zzdaxVar);
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdac
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzdbb.zzC(this.zza, zzdaxVar);
            }
        }, null);
        this.zzq = zzboqVar;
        return zzboqVar.zzc();
    }

    public final zzbjj zza() {
        zzbjj zzbjjVar = this.zzb;
        if (zzbjjVar != null) {
            return zzbjjVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registrableDataClient");
        return null;
    }

    public final zzbjd zzb() {
        zzbjd zzbjdVar = this.zzc;
        if (zzbjdVar != null) {
            return zzbjdVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataClientReader");
        return null;
    }

    public final zzdbi zzc() {
        zzdbi zzdbiVar = this.zzd;
        if (zzdbiVar != null) {
            return zzdbiVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceUsageMetricsSyncRequestSender");
        return null;
    }

    public final com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzd() {
        com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzaVar = this.zzg;
        if (zzaVar != null) {
            return zzaVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceUsageMetricsDao");
        return null;
    }

    public final void zze() {
        zzdss zzdssVar;
        if (zzfrs.zza.zzb()) {
            String[] strArr = this.zzl;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Initializing DeviceUsageMetricsModelImpl on persistent process, this may be undesired behavior!", (4063 - strArr[1].length()) - strArr[0].length())) {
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
        String[] strArr2 = this.zzl;
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str3 : StringsKt.chunked("initialize", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr2[0], sb2.toString());
            }
        }
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzdbb.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
    }
}
