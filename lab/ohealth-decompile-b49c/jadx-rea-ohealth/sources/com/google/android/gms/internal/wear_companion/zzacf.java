package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzacf {
    private final DataMap zza = new DataMap();

    private zzacf() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzacg zza() {
        return new zzacg(this.zza);
    }

    public final zzacf zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzacf(byte[] bArr) {
    }
}
