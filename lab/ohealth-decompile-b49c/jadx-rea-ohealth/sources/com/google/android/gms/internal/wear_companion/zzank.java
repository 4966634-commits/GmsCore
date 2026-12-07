package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzank {
    private final DataMap zza;

    private zzank() {
        this.zza = new DataMap();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzanl zza() {
        return new zzanl(this.zza);
    }

    public final zzank zzb(boolean z) {
        this.zza.putBoolean("system_logging_enabled", z);
        return this;
    }

    public final zzank zzc(boolean z) {
        this.zza.putBoolean("system_logging_enabled_le", z);
        return this;
    }

    public /* synthetic */ zzank(DataMap dataMap, byte[] bArr) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }
}
