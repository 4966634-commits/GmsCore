package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzix {
    final DataMap zza;

    public zzix(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zziw zzb() {
        return new zziw(null);
    }

    public static zzix zzc(byte[] bArr) {
        return new zzix(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzix) {
            return this.zza.equals(((zzix) obj).zza);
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

    public final int zzd() {
        return this.zza.getInt("version", 0);
    }

    public final String zze() {
        return this.zza.getString("chat_mime_types", "");
    }
}
