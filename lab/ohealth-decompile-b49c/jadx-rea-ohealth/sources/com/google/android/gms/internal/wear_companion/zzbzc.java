package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothDevice;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbzc {
    private final BluetoothDevice zza;
    private final String zzb;

    public zzbzc(BluetoothDevice device) {
        Intrinsics.checkNotNullParameter(device, "device");
        this.zza = device;
        this.zzb = zza().zza();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzbzc) && Intrinsics.areEqual(this.zza, ((zzbzc) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return zza().toString();
    }

    public final zzbyb zza() {
        zzbya zzbyaVar = zzbyb.zza;
        BluetoothDevice bluetoothDevice = this.zza;
        Intrinsics.checkNotNullParameter(bluetoothDevice, "<this>");
        String address = bluetoothDevice.getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
        return new zzbyb(address, null);
    }

    public final String zzb() {
        return this.zzb;
    }
}
