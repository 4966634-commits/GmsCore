package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzgc {
    private final DataMap zza = new DataMap();

    private zzgc() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzgd zza() {
        return new zzgd(this.zza);
    }

    public final zzgc zzb(int i) {
        this.zza.putInt("retry_count", i);
        return this;
    }

    public final zzgc zzc(int i) {
        this.zza.putInt("status", zzgb.zza(i));
        return this;
    }

    public /* synthetic */ zzgc(byte[] bArr) {
    }
}
