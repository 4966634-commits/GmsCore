package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzro {
    private final DataMap zza = new DataMap();

    private zzro() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzrp zza() {
        return new zzrp(this.zza);
    }

    public final zzro zzb(byte[] bArr) {
        this.zza.putByteArray("mediacontrols.hash_bytes", bArr);
        return this;
    }

    public /* synthetic */ zzro(byte[] bArr) {
    }
}
