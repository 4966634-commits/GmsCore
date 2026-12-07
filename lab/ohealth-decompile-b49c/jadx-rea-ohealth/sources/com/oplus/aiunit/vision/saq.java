package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import java.util.Queue;

/* loaded from: classes7.dex */
public interface saq {
    String a();

    void a(String str, Queue queue, com.lifesense.plugin.ble.device.a.c cVar);

    void b();

    int c();

    LSUpgradeState d();

    Queue e();

    void f(BluetoothDevice bluetoothDevice, Queue queue, boolean z, com.lifesense.plugin.ble.device.a.c cVar);

    void g(e5q e5qVar);

    LSConnectState h();

    LSDeviceInfo l();

    Handler n();
}
