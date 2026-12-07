package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;

/* loaded from: classes12.dex */
public class u88 {
    public static ModuleInfo a(String str) {
        DeviceInfo deviceInfoByNodeId = zr5.k().getDeviceInfoByNodeId(str);
        if (deviceInfoByNodeId != null) {
            return deviceInfoByNodeId.getConnectedModuleInfo();
        }
        return null;
    }

    public static int b(int i) {
        return xs3.b(i) ? 1 : 3;
    }

    public static int c(int i) {
        return xs3.b(i) ? 2048 : 102400;
    }
}
