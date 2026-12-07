package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcle extends zzclk {
    private final String zzb;
    private final String zzc;

    public zzcle(zzbpo state, zzbpp zzbppVar) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.zzb = "terms-of-service-step-".concat(zzcll.zza(state, zzbppVar));
        this.zzc = zzckh.zza(zzbppVar, state, "Number of times terms of service step in OOBE was ", (byte) 50);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzb;
    }
}
