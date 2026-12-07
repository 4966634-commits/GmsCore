package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzacl {
    private final DataMap zza = new DataMap();

    private zzacl() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzacm zza() {
        return new zzacm(this.zza);
    }

    public final zzacl zzb(String str) {
        this.zza.putString("message_text", str);
        return this;
    }

    public final zzacl zzc(String str) {
        this.zza.putString("message_text_raw", str);
        return this;
    }

    public final zzacl zzd(String str) {
        this.zza.putString("message_sender", str);
        return this;
    }

    public final zzacl zze(String str) {
        this.zza.putString("message_sender_raw", str);
        return this;
    }

    public final zzacl zzf(String str) {
        this.zza.putString("message_data", str);
        return this;
    }

    public final zzacl zzg(String str) {
        this.zza.putString("message_data_mime_type", str);
        return this;
    }

    public final zzacl zzh(long j) {
        this.zza.putLong("message_timestamp", j);
        return this;
    }

    public final zzacl zzi(String str) {
        this.zza.putString("message_sender_key", str);
        return this;
    }

    public final zzacl zzj(Asset asset) {
        this.zza.putAsset("message_image", asset);
        return this;
    }

    public final zzacl zzk(Asset asset) {
        this.zza.putAsset("sender_avatar", asset);
        return this;
    }

    public /* synthetic */ zzacl(byte[] bArr) {
    }
}
