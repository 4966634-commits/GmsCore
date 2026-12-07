package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzdp {
    private final DataMap zza = new DataMap();

    private zzdp() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzdq zza() {
        return new zzdq(this.zza);
    }

    public final zzdp zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public final zzdp zzc(long j) {
        this.zza.putLong("request_id", j);
        return this;
    }

    public /* synthetic */ zzdp(byte[] bArr) {
    }
}
