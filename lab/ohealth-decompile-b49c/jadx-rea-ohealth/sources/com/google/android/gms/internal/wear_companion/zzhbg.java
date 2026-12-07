package com.google.android.gms.internal.wear_companion;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzhbg {
    private static final long zza;
    private static final zzdbp zzb;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zza = DurationKt.toDuration(10, DurationUnit.SECONDS);
        zzb = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[FrpStatusManager]");
    }

    public static final long zza() {
        return zza;
    }
}
