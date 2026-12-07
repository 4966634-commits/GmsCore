package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbwy extends zzbir {
    final /* synthetic */ zzbxj zza;

    public zzbwy(zzbxj zzbxjVar) {
        this.zza = zzbxjVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        zzbxj zzbxjVar = this.zza;
        String[] strArr = zzbxjVar.zzh;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("v2 Received data event", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzbxjVar.zzy();
        DataItem dataItem = dataEvent.getDataItem();
        Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
        zzbxjVar.zzL(dataItem);
    }
}
