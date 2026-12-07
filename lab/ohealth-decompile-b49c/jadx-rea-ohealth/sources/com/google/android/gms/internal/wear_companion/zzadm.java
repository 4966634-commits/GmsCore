package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzadm {
    private final DataMap zza = new DataMap();

    private zzadm() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzadn zza() {
        return new zzadn(this.zza);
    }

    public final zzadm zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzadm(byte[] bArr) {
    }
}
