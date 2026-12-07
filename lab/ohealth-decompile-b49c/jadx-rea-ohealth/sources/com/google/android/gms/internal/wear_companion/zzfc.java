package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzfc {
    private final DataMap zza = new DataMap();

    private zzfc() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzfd zza() {
        return new zzfd(this.zza);
    }

    public final zzfc zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public /* synthetic */ zzfc(byte[] bArr) {
    }
}
