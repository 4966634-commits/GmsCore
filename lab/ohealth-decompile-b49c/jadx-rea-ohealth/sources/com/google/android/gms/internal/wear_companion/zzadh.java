package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzadh {
    private final DataMap zza = new DataMap();

    private zzadh() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzadi zza() {
        return new zzadi(this.zza);
    }

    public final zzadh zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public final zzadh zzc(String str) {
        this.zza.putString("return_key", str);
        return this;
    }

    public final zzadh zzd(String str) {
        this.zza.putString("label_html", str);
        return this;
    }

    public final zzadh zze(boolean z) {
        this.zza.putBoolean("allowFreeFormInput", z);
        return this;
    }

    public /* synthetic */ zzadh(byte[] bArr) {
    }
}
