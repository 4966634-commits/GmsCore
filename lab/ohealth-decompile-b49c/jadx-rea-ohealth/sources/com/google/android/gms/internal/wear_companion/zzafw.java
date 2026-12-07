package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzafw {
    private final DataMap zza;

    private zzafw() {
        this.zza = new DataMap();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzafx zza() {
        return new zzafx(this.zza);
    }

    public final zzafw zzb() {
        this.zza.remove("activity_options_wake_phone");
        return this;
    }

    public /* synthetic */ zzafw(DataMap dataMap, byte[] bArr) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }
}
