package com.google.android.gms.internal.wear_companion;

import android.annotation.TargetApi;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import java.util.List;

@TargetApi(21)
/* loaded from: classes3.dex */
public final class zzbha {
    private final BluetoothLeScanner zza;

    private zzbha(BluetoothLeScanner bluetoothLeScanner) {
        this.zza = bluetoothLeScanner;
    }

    public static zzbha zzc(BluetoothLeScanner bluetoothLeScanner) {
        if (bluetoothLeScanner == null) {
            return null;
        }
        return new zzbha(bluetoothLeScanner);
    }

    public final void zza(List list, ScanSettings scanSettings, zzbhc zzbhcVar) {
        this.zza.startScan((List<ScanFilter>) list, scanSettings, zzbhcVar.zzc());
    }

    public final void zzb(zzbhc zzbhcVar) {
        this.zza.stopScan(zzbhcVar.zzc());
    }
}
