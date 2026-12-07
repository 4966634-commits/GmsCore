package com.google.android.gms.wearable;

@zzv
/* loaded from: classes3.dex */
public class CloudSyncOptInStatus {
    private final boolean zza;
    private final boolean zzb;

    public CloudSyncOptInStatus(boolean z, boolean z2) {
        this.zza = z;
        this.zzb = z2;
    }

    @zzv
    public boolean isOptInOrOutDone() {
        return this.zza;
    }

    @zzv
    public boolean isOptedIn() {
        return this.zzb;
    }
}
