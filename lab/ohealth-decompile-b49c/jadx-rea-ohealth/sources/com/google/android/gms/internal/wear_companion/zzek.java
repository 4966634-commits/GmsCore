package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzek {
    private final DataMap zza = new DataMap();

    private zzek() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzel zza() {
        return new zzel(this.zza);
    }

    public final zzek zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzek(byte[] bArr) {
    }
}
