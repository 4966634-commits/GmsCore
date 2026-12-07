package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzagg {
    final DataMap zza;

    public zzagg(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzagf zzb() {
        return new zzagf(null);
    }

    public static zzagg zzc(byte[] bArr) {
        return new zzagg(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzagg) {
            return this.zza.equals(((zzagg) obj).zza);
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

    public final zzage zzd() {
        return new zzage(this.zza.getDataMap("com.google.android.clockwork.actions.RpcWithCallback.result"));
    }
}
