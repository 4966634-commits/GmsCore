package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzrq {
    private final DataMap zza = new DataMap();

    private zzrq() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzrr zza() {
        return new zzrr(this.zza);
    }

    public final zzrq zzb(String str) {
        this.zza.putString("mediacontrols.custom_action_action", str);
        return this;
    }

    public final zzrq zzc(String str) {
        this.zza.putString("mediacontrols.custom_action_name", str);
        return this;
    }

    public final zzrq zzd(Asset asset) {
        this.zza.putAsset("mediacontrols.custom_action_icon", asset);
        return this;
    }

    public /* synthetic */ zzrq(byte[] bArr) {
    }
}
