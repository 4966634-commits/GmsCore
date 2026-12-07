package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import com.google.android.libraries.wear.companion.deviceusagemetrics.DeviceUsageMetricsModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
public final class zzdax extends zzbir {
    final /* synthetic */ zzdbb zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ long zzc;

    public zzdax(zzdbb zzdbbVar, long j, long j2) {
        this.zza = zzdbbVar;
        this.zzb = j;
        this.zzc = j2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getDataItem().getUri().getPath() != null) {
            Object objFreeze = dataEvent.getDataItem().freeze();
            Intrinsics.checkNotNullExpressionValue(objFreeze, "freeze(...)");
            zzdbb zzdbbVar = this.zza;
            BuildersKt__Builders_commonKt.launch$default(zzdbbVar.zzo, null, null, new zzdaw(zzdbbVar, (DataItem) objFreeze, this.zzb, this.zzc, null), 3, null);
            zzdbbVar.zzU(this);
            return;
        }
        zzdbb zzdbbVar2 = this.zza;
        String[] strArr = zzdbbVar2.zzn;
        if (Log.isLoggable(strArr[0], 5)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(dataEvent).length() + 25);
            dataEvent.toString();
            for (String str : StringsKt.chunked("Null path for dataEvent: ".concat(String.valueOf(dataEvent)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
        zzdbbVar2.zzW(DeviceUsageMetricsModel.FailureReason.PROCESSING_FAILED);
        zzdbbVar2.zzU(this);
    }
}
