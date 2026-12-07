package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhxs {
    private final zzcjc zza;

    public zzhxs(zzcjc sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.zza = sharedPreferences;
    }

    public final String zza() {
        String strZza = this.zza.zza("KEY_PENDING_SETUP_WATCH", "");
        if (strZza.length() == 0) {
            return null;
        }
        return strZza;
    }

    public final void zzb(String str) {
        if (str == null || str.length() == 0) {
            this.zza.zze("KEY_PENDING_SETUP_WATCH");
        } else {
            this.zza.zzb("KEY_PENDING_SETUP_WATCH", str);
        }
    }
}
