package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzafx {
    final DataMap zza;

    public zzafx(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzafx) {
            return this.zza.equals(((zzafx) obj).zza);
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

    public final zzafw zzb() {
        return new zzafw(this.zza, null);
    }

    public final boolean zzc() {
        return this.zza.getBoolean("activity_options_wake_phone", false);
    }
}
