package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothDevice;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbzd {
    public static final zzbzc zza(BluetoothDevice bluetoothDevice) {
        Intrinsics.checkNotNullParameter(bluetoothDevice, "<this>");
        return new zzbzc(bluetoothDevice);
    }

    public static final zzbzc zzb(Bundle bundle, String str) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter("android.bluetooth.device.extra.DEVICE", "key");
        if (Build.VERSION.SDK_INT >= 34) {
            parcelable = (Parcelable) bundle.getParcelable("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class);
        } else {
            Parcelable parcelable2 = bundle.getParcelable("android.bluetooth.device.extra.DEVICE");
            if (true != (parcelable2 instanceof BluetoothDevice)) {
                parcelable2 = null;
            }
            parcelable = (BluetoothDevice) parcelable2;
        }
        BluetoothDevice bluetoothDevice = (BluetoothDevice) parcelable;
        if (bluetoothDevice != null) {
            return zza(bluetoothDevice);
        }
        return null;
    }
}
