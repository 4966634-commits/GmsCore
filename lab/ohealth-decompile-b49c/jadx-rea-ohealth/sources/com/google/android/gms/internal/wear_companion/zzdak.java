package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import com.google.android.libraries.wear.companion.deviceusagemetrics.DeviceUsageMetricsModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdak extends zzbir {
    final /* synthetic */ zzdbb zza;

    public zzdak(zzdbb zzdbbVar) {
        this.zza = zzdbbVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        zzboq zzboqVar;
        zzaou zzaouVarZzd;
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getDataItem().getUri().getPath() == null) {
            zzdbb zzdbbVar = this.zza;
            String[] strArr = zzdbbVar.zzm;
            if (Log.isLoggable(strArr[0], 6)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(String.valueOf(dataEvent).length() + 25);
                dataEvent.toString();
                for (String str : StringsKt.chunked("Null path for dataEvent: ".concat(String.valueOf(dataEvent)), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
            }
            zzdbbVar.zzN(DeviceUsageMetricsModel.FailureReason.PROCESSING_FAILED);
            zzdbbVar.zzM();
            return;
        }
        Object objFreeze = dataEvent.getDataItem().freeze();
        Intrinsics.checkNotNullExpressionValue(objFreeze, "freeze(...)");
        try {
            try {
                byte[] data = ((DataItem) objFreeze).getData();
                zzboqVar = null;
                zzaouVarZzd = data != null ? zzaou.zzd(data) : null;
            } catch (zzjkj unused) {
                zzdbb zzdbbVar2 = this.zza;
                zzdbbVar2.zzN(DeviceUsageMetricsModel.FailureReason.PROCESSING_FAILED);
                String[] strArr2 = zzdbbVar2.zzl;
                if (Log.isLoggable(strArr2[0], 6)) {
                    for (String str3 : StringsKt.chunked("Unable to parse DiskUsage proto", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str4 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.e(strArr2[0], sb2.toString());
                    }
                }
            }
            if (zzaouVarZzd == null) {
                zzdbb zzdbbVar3 = this.zza;
                String[] strArr3 = zzdbbVar3.zzl;
                if (Log.isLoggable(strArr3[0], 6)) {
                    for (String str5 : StringsKt.chunked("Disk usage payload received from DataItem: null ", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                        String str6 = strArr3[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb3.append(str6);
                        sb3.append(" ");
                        sb3.append(str5);
                        Log.e(strArr3[0], sb3.toString());
                    }
                }
                zzdbbVar3.zzN(DeviceUsageMetricsModel.FailureReason.PROCESSING_FAILED);
                zzdbbVar3.zzM();
                return;
            }
            zzdbb zzdbbVar4 = this.zza;
            DeviceUsageMetricsModel.DiskUsage diskUsageZzL = zzdbbVar4.zzL(zzaouVarZzd);
            String[] strArr4 = zzdbbVar4.zzm;
            String str7 = strArr4[0];
            if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                for (String str8 : StringsKt.chunked("MetricResponse Status: Success", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                    String str9 = strArr4[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb4.append(str9);
                    sb4.append(" ");
                    sb4.append(str8);
                    Log.d(strArr4[0], sb4.toString());
                }
            }
            zzboq zzboqVar2 = zzdbbVar4.zzp;
            if (zzboqVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diskUsageMetricsSource");
            } else {
                zzboqVar = zzboqVar2;
            }
            zzboqVar.zzb(new DeviceUsageMetricsModel.MetricsResponse(DeviceUsageMetricsModel.MetricsResponse.Status.Success.INSTANCE, diskUsageZzL));
            this.zza.zzM();
        } catch (Throwable th) {
            this.zza.zzM();
            throw th;
        }
    }
}
