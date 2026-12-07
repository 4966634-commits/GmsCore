package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzsa {
    private final DataMap zza = new DataMap();

    private zzsa() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzsb zza() {
        return new zzsb(this.zza);
    }

    public final zzsa zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzsa(byte[] bArr) {
    }
}
