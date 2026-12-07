package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzafz {
    private final DataMap zza = new DataMap();

    private zzafz() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzaga zza() {
        return new zzaga(this.zza);
    }

    public final zzafz zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzafz(byte[] bArr) {
    }
}
