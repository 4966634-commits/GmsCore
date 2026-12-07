package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.google.android.libraries.wear.companion.deviceusagemetrics.database.DeviceUsageMetricsDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzczs implements zzjsm {
    private final zzczr zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzczs(zzczr zzczrVar, zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzczrVar;
        this.zzb = zzjssVar;
        this.zzc = zzjssVar2;
    }

    public static zzczs zza(zzczr zzczrVar, zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzczs(zzczrVar, zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zzb.zzb();
        zzdrl featureFlags = ((zzdrm) this.zzc).zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context, DeviceUsageMetricsDatabase.class, "device-metrics-database");
        zzcyj.zza(builderDatabaseBuilder, featureFlags);
        DeviceUsageMetricsDatabase deviceUsageMetricsDatabase = (DeviceUsageMetricsDatabase) builderDatabaseBuilder.build();
        zzjsr.zzb(deviceUsageMetricsDatabase);
        return deviceUsageMetricsDatabase;
    }
}
