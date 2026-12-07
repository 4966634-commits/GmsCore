package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzach {
    private final DataMap zza = new DataMap();

    private zzach() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzaci zza() {
        return new zzaci(this.zza);
    }

    public final zzach zzb(String str) {
        this.zza.putString("id", str);
        return this;
    }

    public final zzach zzc(long j) {
        this.zza.putLong("timestamp", j);
        return this;
    }

    public /* synthetic */ zzach(byte[] bArr) {
    }
}
