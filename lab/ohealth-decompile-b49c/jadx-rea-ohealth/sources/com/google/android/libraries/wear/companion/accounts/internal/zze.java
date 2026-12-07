package com.google.android.libraries.wear.companion.accounts.internal;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes4.dex */
public final class zze {
    final DataMap zza;

    public zze(DataMap dataMap) {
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
        if (obj instanceof zze) {
            return this.zza.equals(((zze) obj).zza);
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
        return this.zza.containsKey("name");
    }

    public final String zzb() {
        return this.zza.getString("name", "");
    }
}
