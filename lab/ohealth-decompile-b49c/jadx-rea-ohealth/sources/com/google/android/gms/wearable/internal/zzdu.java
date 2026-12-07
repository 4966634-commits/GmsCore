package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
public final class zzdu implements p2h {
    private final Status zza;
    private final ConnectionConfiguration[] zzb;

    public zzdu(Status status, ConnectionConfiguration[] connectionConfigurationArr) {
        this.zza = status;
        this.zzb = connectionConfigurationArr;
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zza;
    }

    public final ConnectionConfiguration[] zza() {
        return this.zzb;
    }
}
