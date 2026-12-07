package com.google.android.gms.internal.wear_companion;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzdwx {
    private static final long zza;
    private static final long zzb;
    private static final long zzc;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        zza = DurationKt.toDuration(500, durationUnit);
        zzb = DurationKt.toDuration(50, durationUnit);
        zzc = DurationKt.toDuration(10, durationUnit);
    }
}
