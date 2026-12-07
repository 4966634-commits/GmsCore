package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzanl {
    final DataMap zza;

    public zzanl(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzank zzb() {
        return new zzank(null);
    }

    public static zzanl zzc(byte[] bArr) {
        return new zzanl(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzanl) {
            return this.zza.equals(((zzanl) obj).zza);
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

    public final zzank zzd() {
        return new zzank(this.zza, null);
    }

    public final boolean zze() {
        return this.zza.getBoolean("system_logging_enabled", false);
    }

    public final boolean zzf() {
        return this.zza.getBoolean("system_logging_enabled_le", false);
    }
}
