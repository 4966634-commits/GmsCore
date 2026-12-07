package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzqe {
    private final DataMap zza = new DataMap();

    private zzqe() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzqf zza() {
        return new zzqf(this.zza);
    }

    public final zzqe zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzqe(byte[] bArr) {
    }
}
