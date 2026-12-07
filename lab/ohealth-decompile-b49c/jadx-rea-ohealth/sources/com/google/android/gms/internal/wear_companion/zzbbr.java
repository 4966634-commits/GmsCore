package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzbbr {
    final DataMap zza;

    public zzbbr(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzbbr zza(byte[] bArr) {
        return new zzbbr(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbbr) {
            return this.zza.equals(((zzbbr) obj).zza);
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

    public final zzbax zzc() {
        zzbax zzbaxVarZzb = zzbax.zzb(this.zza.getInt("SECURITY", 0));
        return zzbaxVarZzb != null ? zzbaxVarZzb : zzbax.SECURITY_NONE;
    }

    public final int zzd() {
        int i = 0;
        int i2 = this.zza.getInt("SETTING_RESULT", 0);
        int i3 = zzbbq.zza;
        if (i2 == 0) {
            i = zzbbq.zza;
        } else if (i2 == 2) {
            i = zzbbq.zzb;
        } else if (i2 == 3) {
            i = zzbbq.zzc;
        }
        return i != 0 ? i : zzbbq.zza;
    }

    public final int zze() {
        int i = 0;
        int i2 = this.zza.getInt("SETTING_FAILURE_REASON", 0);
        int i3 = zzbbp.zza;
        if (i2 == 0) {
            i = zzbbp.zza;
        } else if (i2 == 1) {
            i = zzbbp.zzb;
        } else if (i2 == 2) {
            i = zzbbp.zzc;
        } else if (i2 == 3) {
            i = zzbbp.zzd;
        }
        return i != 0 ? i : zzbbp.zza;
    }
}
