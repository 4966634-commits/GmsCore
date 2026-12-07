package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothGatt;
import android.os.Message;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDisconnectStatus;
import java.util.UUID;

/* loaded from: classes7.dex */
public abstract class z9q extends n3q {
    public abstract void A(daq daqVar);

    public abstract void B(String str);

    public abstract void C(UUID uuid, UUID uuid2, byte[] bArr);

    public abstract void D(daq daqVar);

    public abstract String E();

    public abstract void F(daq daqVar);

    public abstract void G();

    public abstract void H();

    public abstract String I();

    public abstract void n(BluetoothGatt bluetoothGatt);

    public abstract void o(BluetoothGatt bluetoothGatt, int i, int i2);

    public abstract void p(BluetoothGatt bluetoothGatt, int i, xaq xaqVar);

    public abstract void q(BluetoothGatt bluetoothGatt, LSConnectState lSConnectState, int i, int i2);

    public abstract void r(Message message);

    public abstract void s(com.lifesense.plugin.ble.a.a.o oVar, UUID uuid, UUID uuid2);

    public abstract void t(daq daqVar);

    public abstract void u(UUID uuid, UUID uuid2, byte[] bArr, com.lifesense.plugin.ble.a.a.u uVar);

    public abstract boolean v(UUID uuid, int i, byte[] bArr);

    public abstract void w(LSDisconnectStatus lSDisconnectStatus);

    public abstract void x(daq daqVar);

    public abstract void y(String str);

    public abstract void z(UUID uuid, UUID uuid2, byte[] bArr);
}
