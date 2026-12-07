package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;

/* loaded from: classes3.dex */
public final class zzjql {
    private final double zza;
    private final double zzb;

    public zzjql(double d, double d2, double d3, double d4) {
        this.zza = d2;
        this.zzb = d3;
    }

    public final double zza(double d) {
        return this.zza + (this.zzb * AudioStats.AUDIO_AMPLITUDE_NONE);
    }
}
