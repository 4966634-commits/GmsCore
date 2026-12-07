package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
public final class zzdt implements p2h {
    private final Status zza;
    private final boolean zzb;

    public zzdt(Status status, boolean z) {
        this.zza = status;
        this.zzb = z;
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zza;
    }

    public final boolean zza() {
        return this.zzb;
    }
}
