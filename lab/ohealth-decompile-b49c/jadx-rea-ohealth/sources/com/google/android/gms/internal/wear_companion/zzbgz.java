package com.google.android.gms.internal.wear_companion;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothDevice;

@TargetApi(18)
/* loaded from: classes3.dex */
public final class zzbgz {
    private final BluetoothDevice zza;

    private zzbgz(BluetoothDevice bluetoothDevice) {
        this.zza = bluetoothDevice;
    }

    public static zzbgz zze(BluetoothDevice bluetoothDevice) {
        return new zzbgz(bluetoothDevice);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbgz) {
            return this.zza.equals(((zzbgz) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final boolean zza() {
        return this.zza.createBond();
    }

    public final String zzb() {
        return this.zza.getAddress();
    }

    public final String zzc() {
        return this.zza.getName();
    }

    public final BluetoothDevice zzd() {
        return this.zza;
    }
}
