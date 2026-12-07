package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.Set;

/* loaded from: classes2.dex */
public class j22 {
    @SuppressLint({"MissingPermission"})
    public static boolean a(String str) throws NoSuchMethodException, SecurityException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        try {
            Method declaredMethod = BluetoothAdapter.class.getDeclaredMethod("getConnectionState", null);
            declaredMethod.setAccessible(true);
            if (((Integer) declaredMethod.invoke(defaultAdapter, null)).intValue() == 2) {
                Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
                gp4.a("BtUtils", "BluetoothAdapter.STATE_CONNECTED devices:" + bondedDevices.size());
                for (BluetoothDevice bluetoothDevice : bondedDevices) {
                    if (TextUtils.equals(str, bluetoothDevice.getAddress())) {
                        Method declaredMethod2 = BluetoothDevice.class.getDeclaredMethod("isConnected", null);
                        declaredMethod.setAccessible(true);
                        boolean zBooleanValue = ((Boolean) declaredMethod2.invoke(bluetoothDevice, null)).booleanValue();
                        gp4.d("BtUtils", bluetoothDevice.getName() + " " + d7b.a(bluetoothDevice.getAddress()) + " isConnected:" + zBooleanValue);
                        return zBooleanValue;
                    }
                }
            } else {
                Log.e("BtUtils", "isSystemConnect: no con");
            }
            return false;
        } catch (Exception e) {
            gp4.b("BtUtils", "isSystemConnect error:" + e.getMessage());
            return false;
        }
    }
}
