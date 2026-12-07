package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzbbo {
    final DataMap zza;

    public zzbbo(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzbbo zza(byte[] bArr) {
        return new zzbbo(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbbo) {
            return this.zza.equals(((zzbbo) obj).zza);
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
        return this.zza.getString("SSID", "");
    }

    public final boolean zzc() {
        return this.zza.getBoolean("HIDDEN_NETWORK", false);
    }

    public final zzbax zzd() {
        zzbax zzbaxVarZzb = zzbax.zzb(this.zza.getInt("SECURITY", 0));
        return zzbaxVarZzb != null ? zzbaxVarZzb : zzbax.SECURITY_NONE;
    }
}
