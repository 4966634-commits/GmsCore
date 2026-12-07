package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class rop {
    public static String a(Proto.DeviceInfo deviceInfo) {
        return tkp.a(deviceInfo.getDeviceMac()).Z1();
    }

    public static HashMap<String, Object> b(Proto.DeviceInfo deviceInfo, String str) {
        HashMap<String, Object> map = new HashMap<>();
        String firmwareVersion = deviceInfo.getFirmwareVersion();
        String strA = ut7.a(firmwareVersion);
        map.put("skuCode", deviceInfo.getSku());
        map.put("firmwareId", strA);
        map.put("firmwareVersion", firmwareVersion);
        map.put("materialType", str);
        map.put("deviceType", a(deviceInfo));
        map.put("model", deviceInfo.getModel());
        return map;
    }
}
