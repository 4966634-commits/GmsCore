package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothDevice;
import com.lifesense.plugin.ble.data.LSConnectState;

/* loaded from: classes7.dex */
public class y4q implements t8q {
    public final /* synthetic */ vpa a;

    public y4q(vpa vpaVar) {
        this.a = vpaVar;
    }

    @Override // com.oplus.aiunit.vision.t8q
    public void a(int i) throws Throwable {
        this.a.p(i);
    }

    @Override // com.oplus.aiunit.vision.t8q
    public void a(BluetoothDevice bluetoothDevice, LSConnectState lSConnectState) {
        o8q.t().x(bluetoothDevice, lSConnectState);
    }
}
