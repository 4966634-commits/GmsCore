package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzadz {
    private final DataMap zza = new DataMap();

    private zzadz() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzaea zza() {
        return new zzaea(this.zza);
    }

    public final zzadz zzb(String str) {
        this.zza.putString("auth_response_url", str);
        return this;
    }

    public final zzadz zzc(int i) {
        this.zza.putInt("auth_request_id", i);
        return this;
    }

    public final zzadz zzd(String str) {
        this.zza.putString("auth_request_package_name", str);
        return this;
    }

    public /* synthetic */ zzadz(byte[] bArr) {
    }
}
