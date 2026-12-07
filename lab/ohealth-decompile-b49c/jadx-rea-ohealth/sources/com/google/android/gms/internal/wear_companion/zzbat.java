package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzbat {
    private final DataMap zza = new DataMap();

    private zzbat() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzbau zza() {
        return new zzbau(this.zza);
    }

    public final zzbat zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzbat(byte[] bArr) {
    }
}
