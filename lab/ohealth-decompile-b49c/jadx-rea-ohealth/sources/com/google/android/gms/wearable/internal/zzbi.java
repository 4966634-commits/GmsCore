package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
public final class zzbi implements p2h {
    private final Status zza;
    private final String zzb;

    public zzbi(Status status, String str) {
        this.zza = status;
        this.zzb = str;
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zza;
    }

    public final String zza() {
        return this.zzb;
    }
}
