package com.google.android.libraries.wear.companion.accounts.internal;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes4.dex */
public final class zza {
    final DataMap zza;

    public zza(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zza zza(byte[] bArr) {
        return new zza(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zza) {
            return this.zza.equals(((zza) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzb zzb() {
        return new zzb(this.zza.getDataMap("transfer_options"));
    }
}
