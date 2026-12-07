package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzfe {
    private final DataMap zza = new DataMap();

    private zzfe() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzff zza() {
        return new zzff(this.zza);
    }

    public final zzfe zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzfe(byte[] bArr) {
    }
}
