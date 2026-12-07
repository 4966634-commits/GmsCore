package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.watch.screeninfo.ScreenDimensions;
import com.google.android.libraries.wear.companion.watch.screeninfo.ScreenInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzhxz extends zzbir {
    private static final zzhxu zzd = new zzhxu(null);
    public zzbjd zza;
    public zzbjj zzb;
    public zzbmi zzc;
    private final String zze;
    private final String[] zzf;
    private final zzbpe zzg;

    public zzhxz(String nodeId) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zze = nodeId;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        String[] strArrZza = zzbnfVar.zza("WatchScreenInfoModel", sb.toString());
        this.zzf = strArrZza;
        this.zzg = new zzbpe(null);
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzhxz.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        if (Log.isLoggable(strArrZza[0], 4)) {
            for (String str : StringsKt.chunked("Register path for home info data events", (4063 - strArrZza[1].length()) - strArrZza[0].length())) {
                String str2 = strArrZza[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArrZza[0], sb2.toString());
            }
        }
        zzd().zzc(this.zze, "settings/home_info", this);
        zzbmi zzbmiVar = this.zzc;
        if (zzbmiVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
            zzbmiVar = null;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmiVar.zza()), null, null, new zzhxy(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi(DataItem dataItem) {
        String[] strArr = this.zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Updating StreamSources related to screen info", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        DataMap dataMapZzh = zzc().zzh(dataItem);
        zzbat zzbatVarZza = zzbau.zza();
        zzbatVarZza.zzb(dataMapZzh);
        zzbau zzbauVarZza = zzbatVarZza.zza();
        this.zzg.zzb(new ScreenInfo(zzbauVarZza.zzg(), new ScreenDimensions(zzbauVarZza.zzk(), zzbauVarZza.zzl())));
        zzd().zzf(this.zze, "settings/home_info", this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getType() == 1) {
            String[] strArr = this.zzf;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Data event received", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            DataItem dataItem = dataEvent.getDataItem();
            Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
            zzi(dataItem);
            return;
        }
        String[] strArr2 = this.zzf;
        if (Log.isLoggable(strArr2[0], 6)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            Uri uri = dataEvent.getDataItem().getUri();
            StringBuilder sb2 = new StringBuilder(String.valueOf(uri).length() + 44);
            sb2.append("DataItem ");
            sb2.append(uri);
            sb2.append(" deleted. This should never happen.");
            for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                String str4 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.e(strArr2[0], sb3.toString());
            }
        }
    }

    public final zzbjd zzc() {
        zzbjd zzbjdVar = this.zza;
        if (zzbjdVar != null) {
            return zzbjdVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataClientReader");
        return null;
    }

    public final zzbjj zzd() {
        zzbjj zzbjjVar = this.zzb;
        if (zzbjjVar != null) {
            return zzbjjVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registerableDataClient");
        return null;
    }

    public final SingleValueStream zze() {
        return this.zzg.zzc();
    }
}
