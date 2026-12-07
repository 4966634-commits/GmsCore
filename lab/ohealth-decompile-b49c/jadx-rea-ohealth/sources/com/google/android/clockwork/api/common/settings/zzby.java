package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes5.dex */
public final class zzby {
    final DataMap zza;

    public zzby(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzbx zzb() {
        return new zzbx(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzby) {
            return this.zza.equals(((zzby) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final byte[] zza() {
        return this.zza.toByteArray();
    }
}
