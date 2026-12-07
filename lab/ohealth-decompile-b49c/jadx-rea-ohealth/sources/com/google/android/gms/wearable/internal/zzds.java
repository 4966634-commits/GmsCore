package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.CloudSyncOptInStatus;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
public final class zzds implements p2h {
    private final Status zza;
    private final CloudSyncOptInStatus zzb;

    public zzds(Status status, CloudSyncOptInStatus cloudSyncOptInStatus) {
        this.zza = status;
        this.zzb = cloudSyncOptInStatus;
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zza;
    }

    public final CloudSyncOptInStatus zza() {
        return this.zzb;
    }
}
