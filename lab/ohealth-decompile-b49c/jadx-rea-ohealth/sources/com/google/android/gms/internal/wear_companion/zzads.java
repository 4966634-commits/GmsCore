package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;
import com.heytap.accessory.constant.Constants;

/* loaded from: classes3.dex */
public final class zzads {
    private final DataMap zza = new DataMap();

    private zzads() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzadt zza() {
        return new zzadt(this.zza);
    }

    public final zzads zzb(int i) {
        this.zza.putInt("type", i);
        return this;
    }

    public final zzads zzc(String str) {
        this.zza.putString(Constants.EXTRA_INTENT_ACTION, str);
        return this;
    }

    public final zzads zzd(String str) {
        this.zza.putString("package", str);
        return this;
    }

    public final zzads zze(int i) {
        this.zza.putInt("flags", i);
        return this;
    }

    public final zzads zzf(zzadv zzadvVar) {
        this.zza.putDataMap("extras", zzadvVar.zza);
        return this;
    }

    public /* synthetic */ zzads(byte[] bArr) {
    }
}
