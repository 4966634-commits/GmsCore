package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.proxy.service.WearProxyService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfwi implements zzdsr {
    private final Context zza;
    private final zzbpj zzb;
    private final zzfwh zzc;
    private final String[] zzd;

    public zzfwi(Context context, zzbpj eventLogger, zzfwh proxySetupStatusListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(proxySetupStatusListener, "proxySetupStatusListener");
        this.zza = context;
        this.zzb = eventLogger;
        this.zzc = proxySetupStatusListener;
        this.zzd = zzbni.zza(zzfwj.zza(), "[StartupListener]:".concat(String.valueOf(zzdtv.zza.zza())));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String[] strArr = this.zzd;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("onStart()", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzc.zza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(WearProxyService.zza.zza(this.zza, this.zzb, zzcom.zzh));
        if (objM4798errorOrNullimpl != null) {
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str3 : StringsKt.chunked("Failed to start proxy service!", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.w(strArr[0], sb2.toString());
                }
            }
        }
    }
}
