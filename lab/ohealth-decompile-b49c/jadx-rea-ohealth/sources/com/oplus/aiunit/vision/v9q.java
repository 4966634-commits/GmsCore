package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothDevice;
import com.lifesense.plugin.ble.data.LSConnectState;

/* loaded from: classes7.dex */
public class v9q implements t8q {
    public final /* synthetic */ a9q a;

    public v9q(a9q a9qVar) {
        this.a = a9qVar;
    }

    @Override // com.oplus.aiunit.vision.t8q
    public void a(int i) {
        if (i == 10 || i == 13) {
            a9q a9qVar = this.a;
            a9qVar.m(a9qVar.j(a9qVar.f, "onBluetoothStateChanged=" + i, com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
            a9q a9qVar2 = this.a;
            a9qVar2.i0(a9qVar2.k, 0, 0);
        }
    }

    @Override // com.oplus.aiunit.vision.t8q
    public void a(BluetoothDevice bluetoothDevice, LSConnectState lSConnectState) {
    }
}
