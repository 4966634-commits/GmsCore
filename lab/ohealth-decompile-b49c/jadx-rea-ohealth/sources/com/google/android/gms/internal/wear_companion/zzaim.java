package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzaim {
    final DataMap zza;

    public zzaim(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzail zza() {
        return new zzail(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzaim) {
            return this.zza.equals(((zzaim) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final String zzb() {
        return this.zza.getString("product_name", "");
    }

    public final String zzc() {
        return this.zza.getString("manufacturer_name", "");
    }

    public final zzaik zzd() {
        return new zzaik(this.zza.getDataMap("oem_companion_colors"));
    }
}
