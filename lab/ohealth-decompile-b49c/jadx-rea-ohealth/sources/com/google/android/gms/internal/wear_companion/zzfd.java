package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzfd {
    final DataMap zza;

    public zzfd(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzfc zza() {
        return new zzfc(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfd) {
            return this.zza.equals(((zzfd) obj).zza);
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
        return this.zza.containsKey("watch_screen_recording_asset");
    }

    public final Asset zzc() {
        return this.zza.getAsset("watch_screen_recording_asset");
    }
}
