package com.google.android.gms.internal.wear_companion;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzbqr {
    private static final long zza;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zza = DurationKt.toDuration(2, DurationUnit.SECONDS);
    }

    public static final long zza() {
        return zza;
    }
}
