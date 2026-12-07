package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzail {
    private final DataMap zza = new DataMap();

    private zzail() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzaim zza() {
        return new zzaim(this.zza);
    }

    public final zzail zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzail(byte[] bArr) {
    }
}
