package com.google.android.gms.internal.wear_companion;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzdtq {
    private static final String zza;
    private static final long zzb;

    static {
        String strZzb = zzbne.zzb("LockScreenManager");
        zzbni.zzb(strZzb);
        zza = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzb = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }
}
