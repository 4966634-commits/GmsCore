package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzrt {
    final DataMap zza;

    public zzrt(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzrt zza(byte[] bArr) {
        return new zzrt(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzrt) {
            return this.zza.equals(((zzrt) obj).zza);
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
        return this.zza.getString("command", "");
    }

    public final int zzc() {
        return this.zza.getInt("volume", 0);
    }

    public final String zzd() {
        return this.zza.getString("custom_action", "");
    }

    public final boolean zze() {
        return this.zza.containsKey("play_id");
    }

    public final long zzf() {
        return this.zza.getLong("play_id", 0L);
    }

    public final boolean zzg() {
        return this.zza.containsKey("absolute_volume");
    }

    public final float zzh() {
        return this.zza.getFloat("absolute_volume", 0.0f);
    }

    public final boolean zzi() {
        return this.zza.containsKey("current_media_item_position");
    }

    public final long zzj() {
        return this.zza.getLong("current_media_item_position", 0L);
    }

    public final zzrs zzk() {
        return new zzrs(this.zza.getDataMap("custom_action_extras"));
    }

    public final zzrz zzl() {
        int i = this.zza.getInt("rating", -2);
        zzrz zzrzVar = zzrz.RATING_NULL;
        zzrz zzrzVar2 = i != -2 ? i != -1 ? i != 0 ? i != 1 ? null : zzrz.RATING_UP : zzrz.RATING_NONE : zzrz.RATING_DOWN : zzrz.RATING_NULL;
        return zzrzVar2 != null ? zzrzVar2 : zzrz.RATING_NULL;
    }
}
