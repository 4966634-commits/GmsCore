package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzadu {
    private final DataMap zza = new DataMap();

    private zzadu() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzadv zza() {
        return new zzadv(this.zza);
    }

    public final zzadu zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzadu(byte[] bArr) {
    }
}
