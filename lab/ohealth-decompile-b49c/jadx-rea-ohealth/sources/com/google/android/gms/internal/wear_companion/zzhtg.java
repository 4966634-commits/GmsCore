package com.google.android.gms.internal.wear_companion;

import android.content.pm.PackageManager;
import android.util.Log;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzhtg {
    public static final zzhtg zza = new zzhtg();
    private static final String zzb;

    static {
        String strZzb = zzbne.zzb("SdkEventLoggerModule");
        zzbni.zzb(strZzb);
        zzb = strZzb;
    }

    private zzhtg() {
    }

    public final zzbpj zza(PackageManager packageManager, zzdrl featureFlags, zzhtd noOpEventLogger, zzhtb clearcutLoggingClientProxy, zzfyj rowLe) {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(noOpEventLogger, "noOpEventLogger");
        Intrinsics.checkNotNullParameter(clearcutLoggingClientProxy, "clearcutLoggingClientProxy");
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        if (!zzcpw.zza(packageManager, 243112000L) || rowLe.zza()) {
            String str = zzb;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("No-op event logger is provided", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            return noOpEventLogger;
        }
        String str2 = zzb;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Logging client proxy is provided", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        return clearcutLoggingClientProxy;
    }
}
