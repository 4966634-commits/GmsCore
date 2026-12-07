package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzaqg {
    private final DataMap zza = new DataMap();

    private zzaqg() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzaqh zza() {
        return new zzaqh(this.zza);
    }

    public final zzaqg zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzaqg(byte[] bArr) {
    }
}
