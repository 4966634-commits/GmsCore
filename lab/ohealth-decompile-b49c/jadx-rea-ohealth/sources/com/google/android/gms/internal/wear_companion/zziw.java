package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zziw {
    private final DataMap zza = new DataMap();

    private zziw() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzix zza() {
        return new zzix(this.zza);
    }

    public final zziw zzb(int i) {
        this.zza.putInt("version", 7);
        return this;
    }

    public final zziw zzc(String str) {
        this.zza.putString("chat_mime_types", str);
        return this;
    }

    public /* synthetic */ zziw(byte[] bArr) {
    }
}
