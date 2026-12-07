package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.proto.Proto;

/* loaded from: classes2.dex */
public class bt3 {
    public static boolean a(int i, Proto.DeviceInfo deviceInfo) {
        return TextUtils.equals(String.valueOf(i), deviceInfo.getDeviceCategory());
    }

    public static Proto.DeviceInfo b(String str) {
        Proto.DeviceInfo deviceInfoD = null;
        for (t51 t51Var : rnp.j().i().values()) {
            if (TextUtils.equals(t51Var.d().getDeviceMac(), str)) {
                deviceInfoD = t51Var.d();
            }
        }
        return deviceInfoD;
    }

    public static boolean c() {
        Proto.DeviceInfo deviceInfoE = rnp.j().e();
        if (deviceInfoE == null) {
            return false;
        }
        return a(3, deviceInfoE);
    }
}
