package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdfi extends zzbir {
    final /* synthetic */ zzdft zza;
    final /* synthetic */ String zzb;

    public zzdfi(zzdft zzdftVar, String str) {
        this.zza = zzdftVar;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Set<Function1> set;
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        zzdft zzdftVar = this.zza;
        zzbjd zzbjdVar = zzdftVar.zzb;
        DataItem dataItem = dataEvent.getDataItem();
        Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
        zzbjb zzbjbVarZza = zzbjdVar.zza(dataItem);
        if (dataEvent.getType() != 1) {
            String[] strArr = zzdft.zzk;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Received an unexpected data item delete for ".concat(String.valueOf(zzbjbVarZza.zzd())), (4063 - strArr[1].length()) - strArr[0].length())) {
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
        String str3 = this.zzb;
        String[] strArr2 = zzdft.zzk;
        if (Log.isLoggable(strArr2[0], 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            String strZzd = zzbjbVarZza.zzd();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 52 + String.valueOf(strZzd).length());
            sb2.append(" Received esim data item update for peer = ");
            sb2.append(str3);
            sb2.append(", path = ");
            sb2.append(strZzd);
            for (String str4 : StringsKt.chunked(sb2.toString(), length)) {
                String str5 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb3.append(str5);
                sb3.append(" ");
                sb3.append(str4);
                Log.i(strArr2[0], sb3.toString());
            }
        }
        EsimDeviceInfo esimDeviceInfoZzE = zzdftVar.zzE(zzbjbVarZza);
        if (esimDeviceInfoZzE != null) {
            String[] strArr3 = zzdft.zzk;
            if (Log.isLoggable(strArr3[0], 4)) {
                for (String str6 : StringsKt.chunked(" Received EsimDeviceInfo data item for peer = ".concat(String.valueOf(str3)), (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str7 = strArr3[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb4.append(str7);
                    sb4.append(" ");
                    sb4.append(str6);
                    Log.i(strArr3[0], sb4.toString());
                }
            }
            Pair pair = (Pair) zzdftVar.zzi.get(str3);
            if (pair == null || (set = (Set) pair.getFirst()) == null) {
                return;
            }
            for (Function1 function1 : set) {
                String[] strArr4 = zzdft.zzk;
                if (Log.isLoggable(strArr4[0], 4)) {
                    int length2 = (4063 - strArr4[1].length()) - strArr4[0].length();
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str3).length() + 60 + esimDeviceInfoZzE.toString().length());
                    sb5.append("Received EsimDeviceInfo data item for peer = ");
                    sb5.append(str3);
                    sb5.append(", deviceInfo = ");
                    sb5.append(esimDeviceInfoZzE);
                    for (String str8 : StringsKt.chunked(sb5.toString(), length2)) {
                        String str9 = strArr4[1];
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                        sb6.append(str9);
                        sb6.append(" ");
                        sb6.append(str8);
                        Log.i(strArr4[0], sb6.toString());
                    }
                }
                function1.invoke(esimDeviceInfoZzE);
            }
        }
    }
}
