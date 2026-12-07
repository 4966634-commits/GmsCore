package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzacy {
    private final DataMap zza = new DataMap();

    private zzacy() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzacz zza() {
        return new zzacz(this.zza);
    }

    public final zzacy zzb(int i) {
        this.zza.putInt("id", i);
        return this;
    }

    public final zzacy zzc(int i) {
        this.zza.putInt("position", i);
        return this;
    }

    public final zzacy zzd(int i) {
        this.zza.putInt("color", i);
        return this;
    }

    public /* synthetic */ zzacy(byte[] bArr) {
    }
}
