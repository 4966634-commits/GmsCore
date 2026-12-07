package com.heytap.health.devicemanagerimpl.manager;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.er5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.tr5;
import com.oplus.aiunit.vision.yx1;

/* loaded from: classes10.dex */
public class BTStateChangeReceiver extends BroadcastReceiver {
    public static void a(Context context) {
        f2b.c("BTStateReceiver", "registerBTEnableReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        orf.a(context, new BTStateChangeReceiver(), intentFilter, 2);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        f2b.o("BTStateReceiver", "action:" + action);
        if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(action)) {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
            f2b.o("BTStateReceiver", "state:" + intExtra);
            if (intExtra == 12) {
                if (yx1.a.l()) {
                    er5.a.i("bt open");
                    return;
                } else {
                    f2b.g("BTStateReceiver", "BluetoothAdapter.ACTION_STATE_CHANGED checkOS12BluetoothPermission false");
                    return;
                }
            }
            return;
        }
        if ("android.bluetooth.device.action.BOND_STATE_CHANGED".equals(action)) {
            int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1);
            int intExtra3 = intent.getIntExtra("android.bluetooth.device.extra.REASON", -1);
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (bluetoothDevice == null) {
                f2b.g("BTStateReceiver", "device is null");
                return;
            }
            String address = bluetoothDevice.getAddress();
            f2b.c("BTStateReceiver", "BTEnableReceiver address:" + address + ", state:" + intExtra2 + ",reason:" + intExtra3);
            if (10 != intExtra2) {
                if (12 == intExtra2) {
                    lo4.managerApi.setInterceptDevice(address, false, "bluetooth bonded success");
                    return;
                }
                return;
            }
            if (!yx1.a.l()) {
                f2b.g("BTStateReceiver", "BluetoothDevice.ACTION_BOND_STATE_CHANGED checkOS12BluetoothPermission false");
                return;
            }
            for (UserDeviceInfo userDeviceInfo : lo4.managerApi.getBoundDeviceInfos()) {
                if (UserDeviceInfo.isSameDevice(userDeviceInfo, address)) {
                    if (intExtra3 == 9 || intExtra3 == 1) {
                        ip4 ip4Var = lo4.managerApi;
                        ip4Var.setInterceptDevice(userDeviceInfo.getMac(), true, "bluetooth cancel,BT state:" + intExtra2 + ",reason:" + intExtra3);
                        ip4Var.disconnectDeviceByMac(new DMPairParams(userDeviceInfo.getMac(), userDeviceInfo.getModel(), "bt cancel"));
                    }
                    tr5.a.i(userDeviceInfo);
                    return;
                }
            }
        }
    }
}
