package com.google.android.gms.internal.wear_companion;

import android.annotation.TargetApi;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;

@TargetApi(21)
/* loaded from: classes3.dex */
public final class zzbhd {
    private final ScanResult zza;

    private zzbhd(ScanResult scanResult) {
        this.zza = scanResult;
    }

    public static zzbhd zzc(ScanResult scanResult) {
        return new zzbhd(scanResult);
    }

    public final ScanRecord zza() {
        return this.zza.getScanRecord();
    }

    public final zzbgz zzb() {
        return zzbgz.zze(this.zza.getDevice());
    }
}
