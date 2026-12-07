package com.heytap.accessory.pair.apiadapter;

import android.bluetooth.BluetoothDevice;
import android.content.Context;

/* loaded from: classes8.dex */
public interface IBluetoothAdapter {
    boolean cancelBondProcess(BluetoothDevice bluetoothDevice);

    String getAddress(Context context);

    boolean removeBond(BluetoothDevice bluetoothDevice);

    boolean setPairingConfirmation(BluetoothDevice bluetoothDevice, boolean z);
}
