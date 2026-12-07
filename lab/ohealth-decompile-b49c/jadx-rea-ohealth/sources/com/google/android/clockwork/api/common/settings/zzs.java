package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes5.dex */
public final class zzs {
    private final DataMap zza = new DataMap();

    private zzs() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzt zza() {
        return new zzt(this.zza);
    }

    public final zzs zzb(boolean z) {
        this.zza.putBoolean("enabled", z);
        return this;
    }

    public /* synthetic */ zzs(byte[] bArr) {
    }
}
