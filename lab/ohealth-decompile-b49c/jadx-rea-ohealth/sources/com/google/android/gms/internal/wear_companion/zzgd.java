package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzgd {
    final DataMap zza;

    public zzgd(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzgc zzb() {
        return new zzgc(null);
    }

    public static zzgd zzc(byte[] bArr) {
        return new zzgd(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgd) {
            return this.zza.equals(((zzgd) obj).zza);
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

    public final boolean zzd() {
        return this.zza.containsKey("retry_count");
    }

    public final int zze() {
        return this.zza.getInt("retry_count", 0);
    }
}
