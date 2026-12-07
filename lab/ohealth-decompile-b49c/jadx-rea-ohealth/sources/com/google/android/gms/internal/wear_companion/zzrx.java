package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzrx {
    private final DataMap zza = new DataMap();

    private zzrx() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzry zza() {
        return new zzry(this.zza);
    }

    public final zzrx zzb(long j) {
        this.zza.putLong("mediacontrols.queue.id", j);
        return this;
    }

    public final zzrx zzc(String str) {
        this.zza.putString("mediacontrols.queue.description", str);
        return this;
    }

    public final zzrx zzd(String str) {
        this.zza.putString("mediacontrols.queue.media.id", str);
        return this;
    }

    public final zzrx zze(String str) {
        this.zza.putString("mediacontrols.queue.title", str);
        return this;
    }

    public final zzrx zzf(String str) {
        this.zza.putString("mediacontrols.queue.subtitle", str);
        return this;
    }

    public /* synthetic */ zzrx(byte[] bArr) {
    }
}
