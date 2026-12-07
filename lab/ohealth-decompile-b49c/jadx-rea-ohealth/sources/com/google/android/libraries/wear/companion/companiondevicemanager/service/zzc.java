package com.google.android.libraries.wear.companion.companiondevicemanager.service;

import android.content.Intent;
import android.util.Log;
import androidx.annotation.OpenForTesting;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzctd;
import com.google.android.libraries.wear.companion.proxy.service.WearProxyService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@OpenForTesting
/* loaded from: classes4.dex */
public final class zzc {
    private static final zza zza = new zza(null);
    private static final String[] zzd = zzbni.zza(zzctd.zza(), "[ProxyBinding]");
    private final WearCompanionDeviceService zzb;
    private final zzb zzc;

    public zzc(WearCompanionDeviceService companionService) {
        Intrinsics.checkNotNullParameter(companionService, "companionService");
        this.zzb = companionService;
        this.zzc = new zzb();
    }

    public final void zza() {
        String[] strArr = zzd;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("bind", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        WearCompanionDeviceService wearCompanionDeviceService = this.zzb;
        if (wearCompanionDeviceService.bindService(new Intent(wearCompanionDeviceService, (Class<?>) WearProxyService.class), this.zzc, 65)) {
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str3 : StringsKt.chunked("Binding to proxy service starting...", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.i(strArr[0], sb2.toString());
                }
                return;
            }
            return;
        }
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str5 : StringsKt.chunked("Could not bind to proxy service!", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str6 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb3.append(str6);
                sb3.append(" ");
                sb3.append(str5);
                Log.w(strArr[0], sb3.toString());
            }
        }
    }

    public final void zzb() {
        String[] strArr = zzd;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("unbind", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzb.unbindService(this.zzc);
    }
}
