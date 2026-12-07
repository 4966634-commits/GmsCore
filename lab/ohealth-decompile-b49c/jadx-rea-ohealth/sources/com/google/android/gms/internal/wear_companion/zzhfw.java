package com.google.android.gms.internal.wear_companion;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzhfw {
    private static final zzdbp zza = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[ParentalControlsStep]");
    private static final long zzb;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzb = DurationKt.toDuration(10, DurationUnit.SECONDS);
    }
}
