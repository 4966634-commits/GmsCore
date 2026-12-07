package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcld extends zzclk {
    private final String zzb;
    private final String zzc;

    public zzcld(zzbpo state, zzbpp zzbppVar) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.zzb = "sms-permission-step-".concat(zzcll.zza(state, zzbppVar));
        this.zzc = zzckh.zza(zzbppVar, state, "Number of times sms Permission step in OOBE was ", (byte) 48);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzb;
    }
}
