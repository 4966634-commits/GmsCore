package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzacz {
    final DataMap zza;

    public zzacz(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzacy zza() {
        return new zzacy(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzacz) {
            return this.zza.equals(((zzacz) obj).zza);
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
