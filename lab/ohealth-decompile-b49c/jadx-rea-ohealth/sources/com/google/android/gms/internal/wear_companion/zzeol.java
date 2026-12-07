package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeol {
    public static final zzeok zza = new zzeok(null);
    private final zzcjc zzb;

    public zzeol(zzcjc sdkSharedPreferences) {
        Intrinsics.checkNotNullParameter(sdkSharedPreferences, "sdkSharedPreferences");
        this.zzb = sdkSharedPreferences;
    }

    public final long zza() {
        zzcjc zzcjcVar = this.zzb;
        long jZzh = zzcjcVar.zzh("GLOBAL_NOTIFICATION_REVISION_KEY", 0L);
        zzcjcVar.zzi("GLOBAL_NOTIFICATION_REVISION_KEY", 1 + jZzh);
        return jZzh;
    }
}
