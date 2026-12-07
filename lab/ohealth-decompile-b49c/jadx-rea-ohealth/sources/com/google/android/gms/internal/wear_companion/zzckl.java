package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzckl extends zzclk {
    private final String zzb;
    private final String zzc;

    public zzckl(zzbpo state, zzbpp zzbppVar) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.zzb = "day-zero-ota-setup-step-".concat(zzcll.zza(state, zzbppVar));
        this.zzc = zzckh.zza(zzbppVar, state, "Number of times DayZero Ota setup step in OOBE was ", (byte) 51);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzb;
    }
}
