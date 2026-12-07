package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzaqh {
    final DataMap zza;

    public zzaqh(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzaqg zza() {
        return new zzaqg(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzaqh) {
            return this.zza.equals(((zzaqh) obj).zza);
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
        return this.zza.getString("KEY_WATCH_FACE_DISPLAYED_NAME", "");
    }

    public final String zzc() {
        return this.zza.getString("KEY_WATCH_FACE_PACKAGE", "");
    }

    public final String zzd() {
        return this.zza.getString("KEY_WATCH_FACE_ACTIVITY", "");
    }

    public final boolean zze() {
        return this.zza.containsKey("KEY_WATCH_FACE_CONFIG_ACTION_COMPANION");
    }

    public final String zzf() {
        return this.zza.getString("KEY_WATCH_FACE_CONFIG_ACTION_COMPANION", "");
    }

    public final double zzg() {
        return this.zza.getDouble("KEY_WATCH_FACE_RANK", AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    public final int zzh() {
        return this.zza.getInt("KEY_WATCH_FACE_PROMO_POSITION", 0);
    }

    public final int zzi() {
        return this.zza.getInt("KEY_WATCH_FACE_SDK_VERSION", 0);
    }

    public final boolean zzj() {
        return this.zza.getBoolean("KEY_WATCH_FACE_COMPANION_BUILTIN_CONFIGURATION_ENABLED", false);
    }

    public final boolean zzk() {
        return this.zza.getBoolean("KEY_WATCH_FACE_MULTIPLE_FAVORITES_OPT_IN", false);
    }

    public final Asset zzl() {
        return this.zza.getAsset("KEY_WATCH_FACE_PREVIEW");
    }
}
