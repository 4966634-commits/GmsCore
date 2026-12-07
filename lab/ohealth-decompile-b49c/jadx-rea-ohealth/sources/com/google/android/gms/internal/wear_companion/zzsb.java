package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzsb {
    final DataMap zza;

    public zzsb(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzsa zza() {
        return new zzsa(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzsb) {
            return this.zza.equals(((zzsb) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }
}
