package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzaco {
    final DataMap zza;

    public zzaco(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzacn zza() {
        return new zzacn(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzaco) {
            return this.zza.equals(((zzaco) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final void zzb(DataMap dataMap) {
        dataMap.putAll(this.zza);
    }

    public final zzacn zzc() {
        return new zzacn(this.zza, null);
    }

    public final int zzd() {
        return this.zza.getInt("defaults", 0);
    }

    public final long zze() {
        return this.zza.getLong("post_time_millis", 0L);
    }
}
