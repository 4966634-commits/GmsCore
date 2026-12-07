package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.watch.version.VersionInfo;
import com.google.android.libraries.wear.companion.watch.version.VersionInfoModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* loaded from: classes3.dex */
public final class zzhyg implements VersionInfoModel {
    public static final zzhyb zza = new zzhyb(null);
    private final String zzb;
    private final zzbjd zzc;
    private final zzbjj zzd;
    private final CoroutineDispatcher zze;
    private final String[] zzf;
    private final Flow zzg;
    private final ValueStream zzh;

    public zzhyg(String nodeId, zzbjd dataClientReader, zzbjj registerableDataClient, CoroutineDispatcher mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zzb = nodeId;
        this.zzc = dataClientReader;
        this.zzd = registerableDataClient;
        this.zze = mainCoroutineDispatcher;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzf = zzbnfVar.zza("VersionInfoModel", sb.toString());
        Flow flowCallbackFlow = FlowKt.callbackFlow(new zzhyf(this, null));
        this.zzg = flowCallbackFlow;
        this.zzh = zzcjo.zzc(flowCallbackFlow, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), mainCoroutineDispatcher);
    }

    public static final /* synthetic */ VersionInfo zzb(zzhyg zzhygVar, DataItem dataItem) {
        DataMap dataMapZzh = zzhygVar.zzc.zzh(dataItem);
        zzbat zzbatVarZza = zzbau.zza();
        zzbatVarZza.zzb(dataMapZzh);
        zzbau zzbauVarZza = zzbatVarZza.zza();
        int iZzb = zzbauVarZza.zzb();
        String strZzf = zzbauVarZza.zzf();
        Intrinsics.checkNotNullExpressionValue(strZzf, "getHomeVersionName(...)");
        String strZzd = zzbauVarZza.zzd();
        Intrinsics.checkNotNullExpressionValue(strZzd, "getBuildFingerprint(...)");
        String strZzc = zzbauVarZza.zzc();
        Intrinsics.checkNotNullExpressionValue(strZzc, "getBuildType(...)");
        String strZzh = zzbauVarZza.zzh();
        Intrinsics.checkNotNullExpressionValue(strZzh, "getBuildNumber(...)");
        String strZzi = zzbauVarZza.zzi();
        Intrinsics.checkNotNullExpressionValue(strZzi, "getSerialNumber(...)");
        String strZze = zzbauVarZza.zze();
        Intrinsics.checkNotNullExpressionValue(strZze, "getGmsCoreVersionName(...)");
        String strZzj = zzbauVarZza.zzj();
        Intrinsics.checkNotNullExpressionValue(strZzj, "getWatchSku(...)");
        return new VersionInfo(iZzb, strZzf, strZzd, strZzc, strZzh, strZzi, strZze, strZzj);
    }

    @Override // com.google.android.libraries.wear.companion.watch.version.VersionInfoModel
    public final ValueStream<VersionInfo> getVersionInfo() {
        return this.zzh;
    }
}
