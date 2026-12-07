package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.ParcelUuid;
import com.oplus.wearable.linkservice.transport.connect.ipc.client.IpcBtAdapterHelper;
import java.io.IOException;

/* loaded from: classes12.dex */
public class qga {
    public static void a(Context context, BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid) throws IOException {
        r6p.a("IpcBtSocket", "close: ");
        IpcBtAdapterHelper.d(context).g(bluetoothDevice, parcelUuid);
    }

    public static void b(Context context, BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid) throws IOException {
        r6p.a("IpcBtSocket", "connect: ");
        IpcBtAdapterHelper.d(context).c(bluetoothDevice, parcelUuid);
    }

    public static int c(Context context, BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid) throws IOException {
        r6p.a("IpcBtSocket", "inAvailable: ");
        return IpcBtAdapterHelper.d(context).e(bluetoothDevice, parcelUuid);
    }

    public static int d(Context context, BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid, byte[] bArr, int i, int i2) throws IOException {
        r6p.a("IpcBtSocket", "read: ");
        return IpcBtAdapterHelper.d(context).h(bluetoothDevice, parcelUuid, bArr, i, i2);
    }

    public static void e(Context context, BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid, byte[] bArr, int i, int i2, boolean z) throws IOException {
        r6p.a("IpcBtSocket", "write: ");
        IpcBtAdapterHelper.d(context).i(bluetoothDevice, parcelUuid, bArr, i, i2, z);
    }
}
