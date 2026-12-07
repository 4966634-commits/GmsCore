package com.google.android.libraries.wear.companion.init.internal;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzdsl;
import com.google.android.gms.internal.wear_companion.zzfrs;
import java.util.Iterator;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzjj {
    public static final zzjj zza = new zzjj();
    private static final String[] zzb = zzbni.zza(zzdsl.zza(), "[SdkInitializerFactory]");

    private zzjj() {
    }

    public final zzji zza() {
        String strZza = zzdsl.zza();
        if (Log.isLoggable(strZza, 4)) {
            Iterator<String> it = StringsKt.chunked("Companion SDK v6.1.9-eap01 - 6.1.9-eap01:dev@HEAD", 4064 - strZza.length()).iterator();
            while (it.hasNext()) {
                Log.i(strZza, it.next());
            }
        }
        if (zzfrs.zza.zzb()) {
            String[] strArr = zzb;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Using persistent process SDK initializer", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            return new zziv();
        }
        String[] strArr2 = zzb;
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str3 : StringsKt.chunked("Using application process SDK initializer", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr2[0], sb2.toString());
            }
        }
        return new zzf();
    }
}
