package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
public final class zzile extends zzbir {
    final /* synthetic */ zzilr zza;
    final /* synthetic */ zzbpe zzb;

    public zzile(zzilr zzilrVar, zzbpe zzbpeVar) {
        this.zza = zzilrVar;
        this.zzb = zzbpeVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getType() == 2) {
            String[] strArr = this.zza.zzm;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Received data item delete from watch.", (4063 - strArr[1].length()) - strArr[0].length())) {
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
        zzilr zzilrVar = this.zza;
        String[] strArr2 = zzilrVar.zzm;
        if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
            for (String str3 : StringsKt.chunked("Received licenses data item from the watch", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.d(strArr2[0], sb2.toString());
            }
        }
        zzilrVar.zzu(this);
        Object objFreeze = dataEvent.getDataItem().freeze();
        Intrinsics.checkNotNullExpressionValue(objFreeze, "freeze(...)");
        BuildersKt__Builders_commonKt.launch$default(zzilrVar.zzn, null, null, new zzild(zzilrVar, (DataItem) objFreeze, this.zzb, null), 3, null);
    }
}
