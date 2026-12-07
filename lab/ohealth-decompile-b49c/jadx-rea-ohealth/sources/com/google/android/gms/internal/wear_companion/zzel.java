package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzel {
    final DataMap zza;

    public zzel(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzek zza() {
        return new zzek(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzel) {
            return this.zza.equals(((zzel) obj).zza);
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
        return this.zza.getString("bugreport_name", "");
    }

    public final String zzc() {
        return this.zza.getString("screenshot_name", "");
    }

    public final boolean zzd() {
        return this.zza.containsKey("watch_bugreport_asset");
    }

    public final Asset zze() {
        return this.zza.getAsset("watch_bugreport_asset");
    }

    public final boolean zzf() {
        return this.zza.containsKey("watch_screenshot_asset");
    }

    public final Asset zzg() {
        return this.zza.getAsset("watch_screenshot_asset");
    }
}
