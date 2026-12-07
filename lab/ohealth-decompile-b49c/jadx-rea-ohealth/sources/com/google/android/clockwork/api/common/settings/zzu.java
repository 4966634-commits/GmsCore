package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes5.dex */
public final class zzu {
    final DataMap zza;

    public zzu(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzu zza(byte[] bArr) {
        return new zzu(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzu) {
            return this.zza.equals(((zzu) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final boolean zzb() {
        return this.zza.getBoolean("disabled", false);
    }
}
