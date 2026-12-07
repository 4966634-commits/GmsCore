package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.deviceusagemetrics.database.DeviceUsageMetricsDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzczt implements zzjsm {
    private final zzczr zza;
    private final zzjss zzb;

    private zzczt(zzczr zzczrVar, zzjss zzjssVar) {
        this.zza = zzczrVar;
        this.zzb = zzjssVar;
    }

    public static zzczt zzc(zzczr zzczrVar, zzjss zzjssVar) {
        return new zzczt(zzczrVar, zzjssVar);
    }

    public static com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzd(zzczr zzczrVar, DeviceUsageMetricsDatabase deviceUsageMetricsDatabase) {
        Intrinsics.checkNotNullParameter(deviceUsageMetricsDatabase, "deviceUsageMetricsDatabase");
        com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzaVarZza = deviceUsageMetricsDatabase.zza();
        zzjsr.zzb(zzaVarZza);
        return zzaVarZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzb() {
        return zzd(this.zza, (DeviceUsageMetricsDatabase) this.zzb.zzb());
    }
}
