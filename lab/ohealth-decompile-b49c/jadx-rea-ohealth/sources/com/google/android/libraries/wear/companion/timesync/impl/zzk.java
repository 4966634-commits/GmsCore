package com.google.android.libraries.wear.companion.timesync.impl;

import com.google.android.clockwork.api.common.settings.zzbx;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzk {
    public static final zzk zza = new zzk();
    private static final long zzb;
    private static final long zzc;

    static {
        long millis = TimeUnit.DAYS.toMillis(5L);
        zzb = millis + millis;
        zzc = -1L;
    }

    private zzk() {
    }

    public final void zza(TimeZone tz, zzbx timezoneSettingBuilder) {
        Intrinsics.checkNotNullParameter(tz, "tz");
        Intrinsics.checkNotNullParameter(timezoneSettingBuilder, "timezoneSettingBuilder");
        long jCurrentTimeMillis = zzc;
        if (jCurrentTimeMillis == -1) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j = jCurrentTimeMillis;
        long j2 = j + zzb;
        long jZza = zzaj.zza.zza(tz, j, j2);
        int offset = tz.getOffset(j2);
        timezoneSettingBuilder.zzb(tz.getID());
        timezoneSettingBuilder.zzc(tz.getOffset(j));
        timezoneSettingBuilder.zzd(tz.getRawOffset());
        timezoneSettingBuilder.zzg(j);
        timezoneSettingBuilder.zze(jZza);
        timezoneSettingBuilder.zzf(offset);
    }
}
