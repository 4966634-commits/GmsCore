package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes5.dex */
public final class zzcm {
    final DataMap zza;

    public zzcm(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzcl zzb() {
        return new zzcl(null);
    }

    public static zzcm zzc(byte[] bArr) {
        return new zzcm(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcm) {
            return this.zza.equals(((zzcm) obj).zza);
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

    public final zzcl zzd() {
        return new zzcl(this.zza, null);
    }

    public final int zze() {
        int i = 0;
        int i2 = this.zza.getInt("settings.COMMAND", 0);
        int i3 = zzbz.zza;
        if (i2 == 0) {
            i = zzbz.zza;
        } else if (i2 == 1) {
            i = zzbz.zzb;
        } else if (i2 == 2) {
            i = zzbz.zzc;
        } else if (i2 == 3) {
            i = zzbz.zzd;
        }
        return i != 0 ? i : zzbz.zza;
    }
}
