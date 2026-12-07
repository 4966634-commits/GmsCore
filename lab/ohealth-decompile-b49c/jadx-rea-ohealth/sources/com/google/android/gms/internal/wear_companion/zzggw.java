package com.google.android.gms.internal.wear_companion;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzggw {
    public static final /* synthetic */ int zza = 0;
    private static final long zzb;
    private static final long zzc;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzb = DurationKt.toDuration(10, DurationUnit.SECONDS);
        zzc = DurationKt.toDuration(5, DurationUnit.MINUTES);
    }
}
