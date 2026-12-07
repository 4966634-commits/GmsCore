package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzabz {
    final DataMap zza;

    public zzabz(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzabz zza(byte[] bArr) {
        return new zzabz(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzabz) {
            return this.zza.equals(((zzabz) obj).zza);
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
        return this.zza.getString("com.google.android.clockwork.actions.RpcWithCallback.invocation_id", "");
    }

    public final String zzc() {
        return this.zza.getString("rpc_command", "");
    }

    public final String zzd() {
        return this.zza.getString("intent_id", "");
    }

    public final boolean zze() {
        return this.zza.containsKey("remote_input_results");
    }

    public final zzadj zzf() {
        return new zzadj(this.zza.getDataMap("remote_input_results"));
    }
}
