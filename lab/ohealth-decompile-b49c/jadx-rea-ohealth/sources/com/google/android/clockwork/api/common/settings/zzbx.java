package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes5.dex */
public final class zzbx {
    private final DataMap zza = new DataMap();

    private zzbx() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzby zza() {
        return new zzby(this.zza);
    }

    public final zzbx zzb(String str) {
        this.zza.putString("settings.TIME_ZONE", str);
        return this;
    }

    public final zzbx zzc(int i) {
        this.zza.putInt("settings.CURRENT_UTC_OFFSET", i);
        return this;
    }

    public final zzbx zzd(int i) {
        this.zza.putInt("settings.RAW_UTC_OFFSET", i);
        return this;
    }

    public final zzbx zze(long j) {
        this.zza.putLong("settings.TIME_CHANGE_DATE", j);
        return this;
    }

    public final zzbx zzf(int i) {
        this.zza.putInt("settings.OFFSET_AFTER_TIME_CHANGE", i);
        return this;
    }

    public final zzbx zzg(long j) {
        this.zza.putLong("settings.OFFSET_CALC_DATE", j);
        return this;
    }

    public /* synthetic */ zzbx(byte[] bArr) {
    }
}
