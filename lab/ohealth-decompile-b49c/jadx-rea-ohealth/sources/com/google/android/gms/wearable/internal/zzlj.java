package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
public final class zzlj implements p2h {
    private final Status zza;
    private final byte[] zzb;

    public zzlj(Status status, int i, byte[] bArr) {
        this.zza = status;
        this.zzb = bArr;
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zza;
    }

    public final byte[] zza() {
        return this.zzb;
    }
}
