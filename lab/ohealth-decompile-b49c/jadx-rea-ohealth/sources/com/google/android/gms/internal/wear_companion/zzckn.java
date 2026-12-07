package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzckn extends zzclk {
    private final String zzb;
    private final String zzc;

    public zzckn(zzbpo state, zzbpp zzbppVar) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.zzb = "esim-setup-step-".concat(zzcll.zza(state, zzbppVar));
        this.zzc = zzckh.zza(zzbppVar, state, "Number of times esim setup step in OOBE was ", (byte) 44);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzb;
    }
}
