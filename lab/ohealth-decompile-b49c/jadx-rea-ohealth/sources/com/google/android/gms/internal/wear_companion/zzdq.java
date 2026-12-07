package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzdq {
    final DataMap zza;

    public zzdq(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzdp zzb() {
        return new zzdp(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzdq) {
            return this.zza.equals(((zzdq) obj).zza);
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

    public final boolean zzc() {
        return this.zza.containsKey("timestamp");
    }

    public final long zzd() {
        return this.zza.getLong("timestamp", 0L);
    }

    public final boolean zze() {
        return this.zza.containsKey("stats_info");
    }

    public final zzdr zzf() {
        return new zzdr(this.zza.getDataMap("stats_info"));
    }
}
