package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzbau {
    final DataMap zza;

    public zzbau(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzbat zza() {
        return new zzbat(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbau) {
            return this.zza.equals(((zzbau) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final int zzb() {
        return this.zza.getInt("WEAR_ANDROID_SDK_VERSION", 0);
    }

    public final String zzc() {
        return this.zza.getString("BUILD_TYPE", "");
    }

    public final String zzd() {
        return this.zza.getString("BUILD_FINGERPRINT", "");
    }

    public final String zze() {
        return this.zza.getString("GMS_CORE_VERSION_NAME", "");
    }

    public final String zzf() {
        return this.zza.getString("HOME_VERSION_NAME", "");
    }

    public final boolean zzg() {
        return this.zza.getBoolean("IS_CIRCULAR", false);
    }

    public final String zzh() {
        return this.zza.getString("BUILD_NUMBER", "");
    }

    public final String zzi() {
        return this.zza.getString("SERIAL_NUMBER", "");
    }

    public final String zzj() {
        return this.zza.getString("WATCH_SKU", "");
    }

    public final int zzk() {
        return this.zza.getInt("SCREEN_HEIGHT_PIXELS", 0);
    }

    public final int zzl() {
        return this.zza.getInt("SCREEN_WIDTH_PIXELS", 0);
    }
}
