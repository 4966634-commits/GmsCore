package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.process.SdkProcess;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdtv {
    public static final zzdtv zza = new zzdtv();
    private static String zzb = "U";

    private zzdtv() {
    }

    public final String zza() {
        return zzb;
    }

    public final void zzb(SdkProcess process, boolean z) {
        String strZza;
        Intrinsics.checkNotNullParameter(process, "process");
        if (z) {
            String strZza2 = com.google.android.libraries.wear.companion.process.zzb.zza(process);
            StringBuilder sb = new StringBuilder(strZza2.length() + 6);
            sb.append("Work(");
            sb.append(strZza2);
            sb.append(")");
            strZza = sb.toString();
        } else {
            strZza = com.google.android.libraries.wear.companion.process.zzb.zza(process);
        }
        zzb = strZza;
    }
}
