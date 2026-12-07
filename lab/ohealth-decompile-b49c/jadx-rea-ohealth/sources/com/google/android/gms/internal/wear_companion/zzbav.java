package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzbav {
    private final DataMap zza = new DataMap();

    private zzbav() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzbaw zza() {
        return new zzbaw(this.zza);
    }

    public final zzbav zzb(String str) {
        this.zza.putString("SSID", str);
        return this;
    }

    public final zzbav zzc(boolean z) {
        this.zza.putBoolean("HIDDEN_NETWORK", z);
        return this;
    }

    public final zzbav zzd(String str) {
        this.zza.putString("KEY", str);
        return this;
    }

    public final zzbav zze(zzbax zzbaxVar) {
        this.zza.putInt("SECURITY", zzbaxVar.zza());
        return this;
    }

    public /* synthetic */ zzbav(byte[] bArr) {
    }
}
