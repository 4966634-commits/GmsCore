package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzady {
    final DataMap zza;

    public zzady(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzady zza(byte[] bArr) {
        return new zzady(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzady) {
            return this.zza.equals(((zzady) obj).zza);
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
        return this.zza.containsKey("auth_request_url");
    }

    public final String zzc() {
        return this.zza.getString("auth_request_url", "");
    }

    public final boolean zzd() {
        return this.zza.containsKey("auth_request_id");
    }

    public final int zze() {
        return this.zza.getInt("auth_request_id", 0);
    }

    public final boolean zzf() {
        return this.zza.containsKey("auth_request_package_name");
    }

    public final String zzg() {
        return this.zza.getString("auth_request_package_name", "");
    }
}
