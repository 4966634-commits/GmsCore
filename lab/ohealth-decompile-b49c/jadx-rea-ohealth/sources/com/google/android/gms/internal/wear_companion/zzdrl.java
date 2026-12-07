package com.google.android.gms.internal.wear_companion;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzdrl {
    private final long zza;
    private final long zzb;
    private final long zzc;

    public zzdrl() {
        Duration.Companion companion = Duration.INSTANCE;
        this.zza = DurationKt.toDuration(250, DurationUnit.MILLISECONDS);
        this.zzb = Duration.INSTANCE.m6304getZEROUwyO8pc();
        DurationKt.toDuration(1, DurationUnit.HOURS);
        this.zzc = DurationKt.toDuration(20, DurationUnit.MINUTES);
    }

    public final long zza() {
        return this.zza;
    }

    public final long zzb() {
        return this.zzb;
    }

    public final long zzc() {
        return this.zzc;
    }
}
