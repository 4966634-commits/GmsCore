package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
public final class zzcha {
    private final long zza;
    private final long zzb;
    private long zzc;

    public /* synthetic */ zzcha(long j, long j2, double d, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = j;
        this.zzb = j2;
        this.zzc = j;
    }

    public final long zza() {
        return this.zzc;
    }

    public final void zzb() {
        this.zzc = this.zza;
    }

    public final void zzc() {
        long jM6243timesUwyO8pc = Duration.m6243timesUwyO8pc(this.zzc, 2.0d);
        this.zzc = jM6243timesUwyO8pc;
        long j = this.zzb;
        if (Duration.m6212compareToLRDsOJo(jM6243timesUwyO8pc, j) > 0) {
            this.zzc = j;
        }
    }
}
