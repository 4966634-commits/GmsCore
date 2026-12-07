package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzadw {
    private final DataMap zza = new DataMap();

    private zzadw() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzadw zza(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public final boolean zzb() {
        return this.zza.containsKey("char_sequence_html");
    }

    public final String zzc() {
        return this.zza.getString("char_sequence_html", "");
    }

    public final boolean zzd() {
        return this.zza.containsKey("string_result");
    }

    public final String zze() {
        return this.zza.getString("string_result", "");
    }

    public /* synthetic */ zzadw(byte[] bArr) {
    }
}
