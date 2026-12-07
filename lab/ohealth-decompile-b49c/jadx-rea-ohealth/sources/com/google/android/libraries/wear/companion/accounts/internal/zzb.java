package com.google.android.libraries.wear.companion.accounts.internal;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes4.dex */
public final class zzb {
    final DataMap zza;

    public zzb(DataMap dataMap) {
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
        if (obj instanceof zzb) {
            return this.zza.equals(((zzb) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final boolean zza() {
        return this.zza.getBoolean("reauth", false);
    }

    public final zze zzb() {
        return new zze(this.zza.getDataMap("target_account"));
    }
}
