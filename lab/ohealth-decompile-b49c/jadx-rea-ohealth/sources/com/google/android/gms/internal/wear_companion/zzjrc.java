package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public final class zzjrc {
    private final zzjqx zza;
    private final zzjqx zzb;
    private final double zzc;
    private final boolean zzd;
    private final int zze;
    private final int zzf;

    public zzjrc(zzjqx zzjqxVar, zzjqx zzjqxVar2, double d, int i, int i2) {
        this.zza = zzjqxVar;
        this.zzb = zzjqxVar2;
        this.zzc = d;
        this.zze = i;
        this.zzd = true;
        this.zzf = i2;
    }

    @NonNull
    public final zzjqx zza() {
        return this.zza;
    }

    @NonNull
    public final zzjqx zzb() {
        return this.zzb;
    }

    public final double zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzd;
    }

    @NonNull
    public final int zze() {
        return this.zze;
    }

    @NonNull
    public final int zzf() {
        return this.zzf;
    }

    public zzjrc(zzjqx zzjqxVar, zzjqx zzjqxVar2, double d, int i, boolean z) {
        this.zza = zzjqxVar;
        this.zzb = zzjqxVar2;
        this.zzc = 10.0d;
        this.zze = i;
        this.zzd = false;
        this.zzf = zzjrb.zza;
    }
}
