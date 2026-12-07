package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes5.dex */
public final class zzcl {
    private final DataMap zza;

    private zzcl() {
        this.zza = new DataMap();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzcm zza() {
        return new zzcm(this.zza);
    }

    public final zzcl zzb(long j) {
        this.zza.putLong("settings.COMPANION_TIME", j);
        return this;
    }

    public final zzcl zzc(int i) {
        this.zza.putInt("settings.COMMAND", zzbz.zza(i));
        return this;
    }

    public /* synthetic */ zzcl(DataMap dataMap, byte[] bArr) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }
}
